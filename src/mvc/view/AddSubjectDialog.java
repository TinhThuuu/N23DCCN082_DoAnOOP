package mvc.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import mvc.controller.DataController;
import mvc.model.Subject;

public class AddSubjectDialog extends JDialog {

    private HomeFrm homeFrm;
    private Subject subject;

    public AddSubjectDialog(HomeFrm parent, boolean modal) {
        super(parent, modal);
        this.homeFrm = parent;
        subject = new Subject();

        setTitle("THÊM MỚI MÔN HỌC");
        setSize(400, 350);
        setLocationRelativeTo(parent);

        initComponents();
        addEventListeners();
        txtSubjectId.setText(subject.getId() + "");
    }

    // Khai báo các thành phần giao diện
    private JLabel lbSubjectTitle;
    private JPanel centerPanel, bottomPanel;
    private JLabel lbSubJectId, lbSubjectName, lbSubjectType, lbNumberOfLesson;
    private JTextField txtSubjectId, txtSubjectName, txtNumberOfLesson;
    private JButton btnAdd, btnClear, btnCancer;
    private JComboBox<String> cbSubjectType;

    private void initComponents() {
        // ... (Code tạo title, panel...)
        lbSubjectTitle = new JLabel("Thêm mới môn học", JLabel.CENTER);
        lbSubjectTitle.setFont(new Font("Arial", Font.BOLD, 25));
        lbSubjectTitle.setForeground(Color.BLUE);
        this.add(lbSubjectTitle, BorderLayout.NORTH);

        centerPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- SỬA LOGIC HIỂN THỊ ID ---
        // Hàng 1
        lbSubJectId = new JLabel("Mã môn học:");
        // "Nhìn trộm" ID tiếp theo từ lớp Subject mà không làm tăng nó
        txtSubjectId = new JTextField();
        txtSubjectId.setEditable(false);
        centerPanel.add(lbSubJectId);
        centerPanel.add(txtSubjectId);

        // Hàng 2
        lbSubjectName = new JLabel("Tên môn học:");
        txtSubjectName = new JTextField();
        centerPanel.add(lbSubjectName);
        centerPanel.add(txtSubjectName);

        // Hàng 3
        lbSubjectType = new JLabel("Loại môn học:");
        String[] subjectTypes = {"Đại cương", "Cơ sở ngành", "Chuyên ngành bắt buộc",
            "Chuyên ngành tự chọn", "Môn học thay thế"};
        cbSubjectType = new JComboBox<>(subjectTypes);
        centerPanel.add(lbSubjectType);
        centerPanel.add(cbSubjectType);

        // Hàng 4
        lbNumberOfLesson = new JLabel("Số tiết học:");
        txtNumberOfLesson = new JTextField();
        centerPanel.add(lbNumberOfLesson);
        centerPanel.add(txtNumberOfLesson);

        // Phần bottom
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnAdd = new JButton("Thêm mới");
        btnClear = new JButton("Xóa dữ liệu");
        btnCancer = new JButton("Hủy bỏ");
        bottomPanel.add(btnAdd);
        bottomPanel.add(btnClear);
        bottomPanel.add(btnCancer);

        this.add(centerPanel, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addEventListeners() {
        btnCancer.addActionListener(e -> this.dispose());
        btnClear.addActionListener(e -> clearInputData());
        btnAdd.addActionListener(e -> addSubject());
    }

    private void clearInputData() {
        txtSubjectName.setText("");
        txtNumberOfLesson.setText("");
        cbSubjectType.setSelectedIndex(0);
    }

    private void addSubject() {

        var name = txtSubjectName.getText();
        var type = cbSubjectType.getSelectedItem().toString();
        var numOfLessonString = txtNumberOfLesson.getText();
        if (!name.isEmpty() && !numOfLessonString.isEmpty()) {

            subject.setName(name);
            subject.setKind(type);
            subject.setNumOfLesson(Integer.parseInt(numOfLessonString));
            homeFrm.addSubjectCallback(subject);
            JOptionPane.showMessageDialog(rootPane, "Thêm môn học thành công!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(rootPane,
                    "Các ô nhập liệu không được để trống!");
        }

    }
}
