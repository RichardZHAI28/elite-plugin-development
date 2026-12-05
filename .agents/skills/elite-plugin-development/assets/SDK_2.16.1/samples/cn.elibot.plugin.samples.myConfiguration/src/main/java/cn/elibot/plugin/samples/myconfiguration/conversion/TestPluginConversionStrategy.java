package cn.elibot.plugin.samples.myconfiguration.conversion;

import cn.elibot.plugin.samples.myconfiguration.ApiUtils;
import cn.elibot.robot.plugin.domain.persistence.PersistReader;
import cn.elibot.robot.plugin.domain.persistence.PersistWriter;
import cn.elibot.robot.plugin.domain.persistence.PluginConversionStrategy;
import cn.elibot.robot.plugin.domain.tcp.TCP;
import cn.elibot.robot.plugin.domain.value.Acceleration;
import cn.elibot.robot.plugin.domain.value.Angle;
import cn.elibot.robot.plugin.domain.value.AngularAcceleration;
import cn.elibot.robot.plugin.domain.value.AngularSpeed;
import cn.elibot.robot.plugin.domain.value.Current;
import cn.elibot.robot.plugin.domain.value.Force;
import cn.elibot.robot.plugin.domain.value.JointPosition;
import cn.elibot.robot.plugin.domain.value.JointPositions;
import cn.elibot.robot.plugin.domain.value.Length;
import cn.elibot.robot.plugin.domain.value.Momentum;
import cn.elibot.robot.plugin.domain.value.Pose;
import cn.elibot.robot.plugin.domain.value.Position;
import cn.elibot.robot.plugin.domain.value.Power;
import cn.elibot.robot.plugin.domain.value.Pressure;
import cn.elibot.robot.plugin.domain.value.Rotation;
import cn.elibot.robot.plugin.domain.value.Speed;
import cn.elibot.robot.plugin.domain.value.Time;
import cn.elibot.robot.plugin.domain.value.Torque;
import cn.elibot.robot.plugin.domain.value.ValueFactory;
import cn.elibot.robot.plugin.domain.value.Voltage;
import java.util.Arrays;
import java.util.UUID;
import javax.vecmath.Vector3d;

/**
 * @author ELITECO SDK API
 */
public class TestPluginConversionStrategy implements PluginConversionStrategy<TestData> {
    public static final String NODE_NAME = "TestPluginConversionStrategy";

    public TestPluginConversionStrategy() {
    }

    @Override
    public String getNodeName() {
        return NODE_NAME;
    }

    @Override
    public Class<? extends TestData> getSupportedType() {
        return TestData.class;
    }

    private void writeDefaultValue(PersistWriter writer) {
        ValueFactory valueFactory = ApiUtils.apiProvider().getValueFactory();
        writer.startNode("DefaultDataType");
        writer.writeNodeWithValue("DoubleArray", new double[] {-1.0D, -11.0D, -111.0D});
        writer.writeNodeWithValue("ShortArray", new short[] {-11, -22, -33});
        writer.writeNodeWithValue("IntArray", new int[] {1, 2, 3});
        writer.writeNodeWithValue("FloatArray", new float[] {-11.0f, -111.0f, -1111.0f});
        writer.writeNodeWithValue("CharArray", new char[] {'a', 'b', 'c'});
        writer.writeNodeWithValue("ByteArray", new byte[] {3, 7, 9});
        writer.writeNodeWithValue("LongArray", new long[] {3333, 4444, 5555});
        writer.writeNodeWithValue("StringArray", new String[] {"qqs", "swh", "csc"});

        writer.writeNodeWithValue("Vector3dData", new Vector3d(-2.0D, -12.0D, -123.0D));

        TCP tcp = (TCP) ApiUtils.apiProvider().getTCPModel().getTCPs().toArray()[0];
        writer.writeNodeWithValue("TcpData", tcp);

        Pose pose = valueFactory.createPose(1, 2, 3, 4, 5, 6, Length.Unit.MM, Angle.Unit.RAD);
        writer.writeNodeWithValue("PoseData", pose);

        Acceleration acceleration = valueFactory.createAcceleration(0.3, Acceleration.Unit.M_S2);
        writer.writeNodeWithValue("AccelerationData", acceleration);

        Angle angle = valueFactory.createAngle(1, Angle.Unit.RAD);
        writer.writeNodeWithValue("AngleData", angle);

        AngularAcceleration angularAcceleration = valueFactory.createAngularAcceleration(2, AngularAcceleration.Unit.RAD_S2);
        writer.writeNodeWithValue("AngularAccelerationData", angularAcceleration);

        AngularSpeed angularSpeed = valueFactory.createAngularSpeed(3.3, AngularSpeed.Unit.RAD_S);
        writer.writeNodeWithValue("AngularSpeedData", angularSpeed);

        Current current = valueFactory.createCurrent(1.1, Current.Unit.A);
        writer.writeNodeWithValue("CurrentData", current);

        Force force = valueFactory.createForce(2.2, Force.Unit.N);
        writer.writeNodeWithValue("ForceData", force);

        JointPosition jointPosition = valueFactory.createJointPosition(4.4, Angle.Unit.RAD);
        writer.writeNodeWithValue("JointPositionData", jointPosition);

        JointPositions jointPositions = valueFactory.createJointPositions(1, 2, 3, 4, 5, 6, Angle.Unit.RAD);
        writer.writeNodeWithValue("JointPositionsData", jointPositions);

        Length length = valueFactory.createLength(6.6, Length.Unit.M);
        writer.writeNodeWithValue("LengthData", length);

        Momentum momentum = valueFactory.createMomentum(6.7, Momentum.Unit.KG_M_S);
        writer.writeNodeWithValue("MomentumData", momentum);

        Position position = valueFactory.createPosition(1.1, 2.2, 3.3, Length.Unit.M);
        writer.writeNodeWithValue("PositionData", position);

        Power power = valueFactory.createPower(3.2, Power.Unit.W);
        writer.writeNodeWithValue("PowerData", power);

        Pressure pressure = valueFactory.createPressure(3.2, Pressure.Unit.PA);
        writer.writeNodeWithValue("PressureData", pressure);

        Rotation rotation = valueFactory.createRotation(1.1, 2.2, 3.3, Angle.Unit.RAD);
        writer.writeNodeWithValue("RotationData", rotation);

        Speed speed = valueFactory.createSpeed(9.9, Speed.Unit.M_S);
        writer.writeNodeWithValue("SpeedData", speed);

        Time time = valueFactory.createTime(33.9, Time.Unit.S);
        writer.writeNodeWithValue("TimeData", time);

        Torque torque = valueFactory.createTorque(3.9, Torque.Unit.NM);
        writer.writeNodeWithValue("TorqueData", torque);

        Voltage voltage = valueFactory.createVoltage(33, Voltage.Unit.V);
        writer.writeNodeWithValue("VoltageData", voltage);
        writer.endNode();
    }

    private void readDefaultValue(PersistReader reader) {
        if (!reader.isNode("DefaultDataType")) {
            return;
        }
        while (reader.hasMoreNodes()) {
            reader.moveToChildNode();
            Object data = null;
            try {
                if (reader.isNode("Vector3dData")) {
                    data = reader.convertContainedValue(Vector3d.class);
                } else if (reader.isNode("DoubleArray")) {
                    data = Arrays.toString((double[]) reader.convertContainedValue(double[].class));
                } else if (reader.isNode("ShortArray")) {
                    data = Arrays.toString((short[]) reader.convertContainedValue(short[].class));
                } else if (reader.isNode("IntArray")) {
                    data = Arrays.toString((int[]) reader.convertContainedValue(int[].class));
                } else if (reader.isNode("FloatArray")) {
                    data = Arrays.toString((float[]) reader.convertContainedValue(float[].class));
                } else if (reader.isNode("CharArray")) {
                    data = Arrays.toString((char[]) reader.convertContainedValue(char[].class));
                } else if (reader.isNode("ByteArray")) {
                    data = Arrays.toString((byte[]) reader.convertContainedValue(byte[].class));
                } else if (reader.isNode("LongArray")) {
                    data = Arrays.toString((long[]) reader.convertContainedValue(long[].class));
                } else if (reader.isNode("StringArray")) {
                    data = Arrays.toString((String[]) reader.convertContainedValue(String[].class));
                } else if (reader.isNode("PoseData")) {
                    data = reader.convertContainedValue(Pose.class);
                } else if (reader.isNode("TcpData")) {
                    data = reader.convertContainedValue(TCP.class);
                } else if (reader.isNode("AccelerationData")) {
                    data = reader.convertContainedValue(Acceleration.class);
                } else if (reader.isNode("AngleData")) {
                    data = reader.convertContainedValue(Angle.class);
                } else if (reader.isNode("AngularAccelerationData")) {
                    data = reader.convertContainedValue(AngularAcceleration.class);
                } else if (reader.isNode("AngularSpeedData")) {
                    data = reader.convertContainedValue(AngularSpeed.class);
                } else if (reader.isNode("CurrentData")) {
                    data = reader.convertContainedValue(Current.class);
                } else if (reader.isNode("ForceData")) {
                    data = reader.convertContainedValue(Force.class);
                } else if (reader.isNode("JointPositionData")) {
                    data = reader.convertContainedValue(JointPosition.class);
                } else if (reader.isNode("JointPositionsData")) {
                    data = reader.convertContainedValue(JointPositions.class);
                } else if (reader.isNode("LengthData")) {
                    data = reader.convertContainedValue(Length.class);
                } else if (reader.isNode("MomentumData")) {
                    data = reader.convertContainedValue(Momentum.class);
                } else if (reader.isNode("PositionData")) {
                    data = reader.convertContainedValue(Position.class);
                } else if (reader.isNode("PowerData")) {
                    data = reader.convertContainedValue(Power.class);
                } else if (reader.isNode("PressureData")) {
                    data = reader.convertContainedValue(Pressure.class);
                } else if (reader.isNode("RotationData")) {
                    data = reader.convertContainedValue(Rotation.class);
                } else if (reader.isNode("SpeedData")) {
                    data = reader.convertContainedValue(Speed.class);
                } else if (reader.isNode("TimeData")) {
                    data = reader.convertContainedValue(Time.class);
                } else if (reader.isNode("TorqueData")) {
                    data = reader.convertContainedValue(Torque.class);
                } else if (reader.isNode("VoltageData")) {
                    data = reader.convertContainedValue(Voltage.class);
                }
                System.out.println(reader.getNodeName() + ": " + data);
            } catch (Exception ignored) {
            } finally {
                reader.moveToParentNode();
            }
        }
    }

    @Override
    public void marshal(TestData source, PersistWriter writer, String key) {
        writer.startNode(getNodeName());
        writer.addAttribute("key", key);
        writer.addAttribute("testInt", source.getTestInt());
        writer.addAttribute("testBool", source.isTestBool());
        writeDefaultValue(writer);
        writer.endNode();
    }

    @Override
    public void marshal(TestData source, PersistWriter writer) {
        this.marshal(source, writer, UUID.randomUUID().toString());
    }

    @Override
    public TestData unmarshal(PersistReader reader) {
        int i = reader.getIntegerAttribute("testInt");
        boolean b = reader.getBooleanAttribute("testBool");
        while (reader.hasMoreNodes()) {
            reader.moveToChildNode();
            readDefaultValue(reader);
            reader.moveToParentNode();
        }
        TestData testData = new TestData(i, b);
        System.out.println(testData);
        return testData;
    }

}
