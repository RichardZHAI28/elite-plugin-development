package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.dialog.ConfirmationDialogPluginListener;
import cn.elibot.robot.plugin.dialog.DialogPluginMessage;
import cn.elibot.robot.plugin.dialog.DialogReturnPluginValue;
import cn.elibot.robot.plugin.dialog.OptionDialogPluginListener;
import cn.elibot.robot.plugin.domain.PluginApi;
import cn.elibot.robot.plugin.ui.*;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DialogPanel extends JPanel {

    public DialogPanel() {
        JPanel panel = new JPanel(new GridBagLayout());

        JButton b1 = new JButton(Common.change(ResourceSupport.tr("dialog_info")));
        b1.setPreferredSize(new Dimension(150, 35));
        b1.addActionListener(e -> {
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_info_title")))
                    .setHeader(Common.change(ResourceSupport.tr("dialog_info_header"))).setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.INFORMATION_MESSAGE).build();
            DialogReturnPluginValue dialogReturnPluginValue = SwingService.messageDialogService.showBlockConfirmationDialog(dialogPluginMessage);
            System.out.println(dialogPluginMessage.toString() + dialogReturnPluginValue.getId());
        });

        JButton b2 = new JButton(Common.change(ResourceSupport.tr("dialog_success")));
        b2.setPreferredSize(new Dimension(150, 35));
        b2.addActionListener(e -> {
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_success_title")))
                    .setHeader(Common.change(ResourceSupport.tr("dialog_success_header"))).setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.SUCCESS_MESSAGE).build();
            SwingService.messageDialogService.showConfirmationDialog(dialogPluginMessage, new ConfirmationDialogPluginListener() {
                @Override
                public void onYesClicked() {
                    System.out.println(dialogPluginMessage + "点击YES");
                }

                @Override
                public void onNoClicked() {
                    System.out.println(dialogPluginMessage + "点击NO");
                }
            });
        });

        JButton b3 = new JButton(ResourceSupport.tr("dialog_warning"));
        b3.setPreferredSize(new Dimension(150, 35));

        b3.addActionListener(e -> {
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_warning_title")))
                    .setHeader(Common.change(ResourceSupport.tr("dialog_warning_header"))).setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.WARNING_MESSAGE).build();
            DialogReturnPluginValue dialogReturnPluginValue = SwingService.messageDialogService.showBlockConfirmationDialog(dialogPluginMessage);
            System.out.println(dialogPluginMessage.toString() + dialogReturnPluginValue.getId());
        });

        JButton b4 = new JButton(Common.change(ResourceSupport.tr("dialog_error")));
        b4.setPreferredSize(new Dimension(150, 35));
        b4.addActionListener(e -> {
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_error_title")))
                    .setHeader(Common.change(ResourceSupport.tr("dialog_error_header"))).setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.ERROR_MESSAGE).build();
            DialogReturnPluginValue dialogReturnPluginValue = SwingService.messageDialogService.showBlockOkDialog(dialogPluginMessage);
            System.out.println(dialogPluginMessage.toString() + dialogReturnPluginValue.getId());
        });


        JButton b5 = new JButton(Common.change(ResourceSupport.tr("dialog_question")));
        b5.setPreferredSize(new Dimension(150, 35));
        b5.addActionListener(e -> {
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_question_title")))
                    .setHeader(Common.change(ResourceSupport.tr("dialog_question_header")))
                    .setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.QUESTION_MESSAGE).build();
            DialogReturnPluginValue dialogReturnPluginValue = SwingService.messageDialogService.showBlockOkDialog(dialogPluginMessage);
            System.out.println(dialogPluginMessage.toString() + dialogReturnPluginValue.getId());
        });

        JButton b6 = new JButton(Common.change(ResourceSupport.tr("dialog_custom_button")));
        b6.setPreferredSize(new Dimension(150, 35));
        b6.addActionListener(e -> {
            Object[] options = new Object[]{ResourceSupport.tr("dialog_custom_button_1"),
                    ResourceSupport.tr("dialog_custom_button_2"),
                    ResourceSupport.tr("dialog_custom_button_3")};
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_info_title")))
                    .setHeader(Common.change(ResourceSupport.tr("dialog_info_header")))
                    .setOptions(options)
                    .setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.QUESTION_MESSAGE).build();
            SwingService.messageDialogService.showOptionDialog(dialogPluginMessage, new OptionDialogPluginListener() {
                @Override
                public void onCancelClicked() {
                    System.out.println(dialogPluginMessage + "点击取消");
                }

                @Override
                public void onOption1Clicked() {
                    System.out.println(dialogPluginMessage + "点击button1");
                }

                @Override
                public void onOption2Clicked() {
                    System.out.println(dialogPluginMessage + "点击button2");
                }
            });
        });

        JButton b7 = new JButton(Common.change(ResourceSupport.tr("dialog_custom_component")));
        b7.setPreferredSize(new Dimension(150, 35));
        b7.addActionListener(e -> {
            Object[] options = new Object[]{ResourceSupport.tr("dialog_custom_button_1"),
                    ResourceSupport.tr("dialog_custom_button_2"),
                    ResourceSupport.tr("dialog_custom_button_3")};
            JPanel panel1 = new JPanel(new BorderLayout());
            panel1.setSize(new Dimension(500, 100));
            JTextField textField = new JTextField(ResourceSupport.tr("dialog_input_hint"));
            panel1.add(textField, BorderLayout.NORTH);
            panel1.add(new JButton(ResourceSupport.tr("dialog_label_component")));
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_info_title")))
                    .setOptions(options)
                    .setComponent(panel1)
                    .setMessageType(DialogPluginMessage.MessageType.INFORMATION_MESSAGE).build();
            DialogReturnPluginValue dialogReturnPluginValue = SwingService.messageDialogService.showBlockOptionDialog(dialogPluginMessage);
            System.out.println(dialogPluginMessage.toString() + dialogReturnPluginValue.getId());
        });

        JButton b8 = new JButton(Common.change(ResourceSupport.tr("dialog_question")));
        b8.setPreferredSize(new Dimension(150, 35));
        b8.addActionListener(e -> {
            DialogPluginMessage dialogPluginMessage = new DialogPluginMessage.Builder()
                    .setTitle(Common.change(ResourceSupport.tr("dialog_question_title")))
                    .setMessage(Common.change(ResourceSupport.tr("dialog_content")))
                    .setMessageType(DialogPluginMessage.MessageType.QUESTION_MESSAGE).build();
            DialogReturnPluginValue dialogReturnPluginValue = SwingService.messageDialogService.showBlockYesNoCancelDialog(dialogPluginMessage);
            System.out.println(dialogPluginMessage.toString() + dialogReturnPluginValue.getId());
        });

        JButton b9 = new JButton(Common.change(ResourceSupport.tr("dialog_file_chooser")));
        b9.setPreferredSize(new Dimension(150, 35));
        b9.addActionListener(e -> {
            FileChooserView fc = SwingService.fileChooserViewService.createFileChooserView();
            fc.setCurrentDirectory(PluginApi.systemSettings.getTaskPath());
            fc.setFileFilter(new BaseFileFilter[]{new TaskBaseFileFilter()});
            fc.setFileSelectionMode(FileSelectionMode.FILES_AND_DIRECTORIES);
            FileChooserAction action = new FileChooserAction() {
                @Override
                public void onAccept(File selectedFile) {
                    System.out.println("selectedFile: " + fc.getSelectedFile());
                }
            };
            fc.showOpenChooserView(action);
        });

        Common.addComponent(panel, b1, 0, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b2, 0, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b3, 0, 3, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b4, 0, 4, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b5, 0, 5, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b6, 0, 6, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b7, 0, 7, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b8, 0, 8, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b9, 0, 9, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        this.add(panel);
    }

    private static class TaskBaseFileFilter extends BaseFileFilter {
        @Override
        public String getFileExtension() {
            return "task";
        }

        @Override
        public String getDescription() {
            return "Task";
        }
    }
}
