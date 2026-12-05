package cn.elibot.plugin.samples.function;

import cn.elibot.robot.plugin.contribution.configuration.ConfigurationAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.ConfigurationNodeContribution;
import cn.elibot.robot.plugin.domain.data.DataModelWrapper;
import cn.elibot.robot.plugin.domain.function.Function;
import cn.elibot.robot.plugin.domain.function.FunctionException;
import cn.elibot.robot.plugin.domain.function.FunctionModel;
import cn.elibot.robot.plugin.domain.script.ScriptWriter;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class MyFunctionContribution implements ConfigurationNodeContribution {
    private static final String SHOW_MUL_KEY = "function_mul";
    private static final String SHOW_ADD_KEY = "function_add";
    private static final String PAR1 = "arg1";
    private static final String PAR2 = "arg2";
    private static final String FUNCTION_NAME_MUL = "mul_func";
    private static final String FUNCTION_NAME_ADD = "add_func";
    private final MyFunctionNodeView view;
    private final ConfigurationAPIProvider configurationApiProvider;
    private final DataModelWrapper model;

    public MyFunctionContribution(ConfigurationAPIProvider configurationApiProvider, MyFunctionNodeView view, DataModelWrapper model) {
        this.model = model;
        this.view = view;
        this.configurationApiProvider = configurationApiProvider;

        setShow(SHOW_MUL_KEY, isShowMulFunction());
        setShow(SHOW_ADD_KEY, isShowAddFunction());
    }

    @Override
    public void onViewOpen() {
        view.setMulChecked(isShowMulFunction());
        view.setAddChecked(isShowAddFunction());
    }

    @Override
    public void onViewClose() {
        configurationApiProvider.getTCPModel().getTCPs().forEach(e -> System.out.println(e.getDisplayName()));
    }

    @Override
    public void onModelChanged() {
        updateShowMulFunction(isShowMulFunction());
        updateShowAddFunction(isShowAddFunction());
    }

    private boolean isShowMulFunction() {
        return model.getBoolean(SHOW_MUL_KEY) == null ? Boolean.TRUE : model.getBoolean(SHOW_MUL_KEY);
    }

    private boolean isShowAddFunction() {
        return model.getBoolean(SHOW_ADD_KEY) == null ? Boolean.FALSE : model.getBoolean(SHOW_ADD_KEY);
    }

    @Override
    public void generateScript(ScriptWriter writer) {
        writer.appendLine("def " + FUNCTION_NAME_ADD + "(arg1, arg2):");
        writer.appendLine("  return arg1 + arg2");
        writer.appendLine("end");

        writer.appendLine("def " + FUNCTION_NAME_MUL + "(arg1, arg2):");
        writer.appendLine("  return arg1 * arg2");
        writer.appendLine("end");
    }

    public ItemListener getListener(String showKey) {
        return itemEvent -> setShow(showKey, itemEvent.getStateChange() == ItemEvent.SELECTED);
    }

    private void setShow(String showKey, boolean show) {
        if (SHOW_MUL_KEY.equals(showKey)) {
            updateShowMulFunction(show);
        }
        if (SHOW_ADD_KEY.equals(showKey)) {
            updateShowAddFunction(show);
        }
        model.setBoolean(showKey, show);
    }

    private void updateShowMulFunction(boolean enable) {
        if (enable) {
            addFunction(FUNCTION_NAME_MUL, PAR1, PAR2);
        } else {
            removeFunction(FUNCTION_NAME_MUL);
        }
    }

    private void updateShowAddFunction(boolean enable) {
        if (enable) {
            addFunction(FUNCTION_NAME_ADD, PAR1, PAR2);
        } else {
            removeFunction(FUNCTION_NAME_ADD);
        }
    }

    private void addFunction(String name, String... argumentNames) {
        FunctionModel functionModel = configurationApiProvider.getFunctionModel();
        if (functionModel.getFunction(name) == null) {
            try {
                functionModel.addFunction(name, argumentNames);
            } catch (FunctionException ignore) {
            }
        }
    }

    private void removeFunction(String name) {
        FunctionModel functionModel = configurationApiProvider.getFunctionModel();
        Function f = functionModel.getFunction(name);
        if (f != null) {
            functionModel.removeFunction(f);
        }
    }

    @Override
    public void contributionDestruction() {

    }
}
