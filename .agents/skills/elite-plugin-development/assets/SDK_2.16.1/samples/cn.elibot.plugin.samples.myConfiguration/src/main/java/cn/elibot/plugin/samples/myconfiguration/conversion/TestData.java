package cn.elibot.plugin.samples.myconfiguration.conversion;

import cn.elibot.robot.plugin.domain.value.CloneableData;

/**
 * @author ELITECO SDK API
 */
public class TestData implements CloneableData {
    private int testInt;
    private boolean testBool;

    public TestData(int testInt, boolean testBool) {
        this.testInt = testInt;
        this.testBool = testBool;
    }

    public int getTestInt() {
        return testInt;
    }

    public void setTestInt(int testInt) {
        this.testInt = testInt;
    }

    public boolean isTestBool() {
        return testBool;
    }

    public void setTestBool(boolean testBool) {
        this.testBool = testBool;
    }

    @Override
    public String toString() {
        return "TestData{" + "testInt=" + testInt + ", testBool=" + testBool + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.toString().equals(obj.toString());
    }

    @Override
    public CloneableData clone() {
        try {
            TestData clone = (TestData) super.clone();
            clone.setTestBool(this.testBool);
            clone.setTestInt(this.testInt);
            return clone;
        } catch (Exception ignore) {
            return null;
        }
    }
}
