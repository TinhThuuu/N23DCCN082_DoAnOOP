/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import mvc.controller.DataController;
import mvc.controller.DataControllerImp;
import mvc.model.Course;
import mvc.model.Registering;
import mvc.model.Student;
import mvc.model.Subject;

/**
 *
 * @author hoang
 */
public class HomeFrm extends JFrame {

    private DataController dataController;
    private ArrayList<Subject> subjects;
    private ArrayList<Student> students;
    private ArrayList<Registering> registerings;
    private ArrayList<Course> courses;
    private DefaultTableModel modelSubject;

    private JMenuBar menuBar;
    private JMenu fileMenu, editMenu;
    private JMenuItem exitMenuItem;

    private JTabbedPane tabbedPane;
    private JPanel subjectPanel;
    private JPanel studentPanel;
    private JPanel registrationPanel;
    private JPanel coursePanel;

    private JRadioButton rbSortSubjectByNumOfLessonASC,
            rbSortSubjectByNumOfLessonDESC,
            rbSortSubjectByNameASC, rbSortSubjectByNameDESC,
            rbSearchByName, rbSearchByLesson;
    private ButtonGroup sortSubjectButtonGroup, searchSubjectButtonGroup;

    private JButton btnRefreshSubject, btnAddSubject, btnEditSubject,
            btnDeleteSubject, btnSearchSubject;
    private JLabel lbFrom, lbTo;
    private JTextField txtSearchSubjectByName, txtSearchSubjectByLessonFrom,
            txtSearchSubjectByLessonTo;
    private JTable tblSubject;

    private SimpleDateFormat simpleDateFormat;

    //contructor khởi tạo giao diện chính
    public HomeFrm() {
        setTitle("QUẢN LÝ ĐĂNG KÝ MÔN HỌC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        //khởi tạo các thành phần trong homeFrm
        initComponents();

        //đăng ký sự kiện cho các nút khi được click
        addEventListeners();

        //tạo danh sách môn học 
//        subjects = new ArrayList<>();

        //đối tượng để thực hiện các hành động đọc ghi file, sx, tìm kiếm....
        dataController = new DataControllerImp();

        simpleDateFormat = new SimpleDateFormat("dd/MM/yyy HH:mm:ss");
        //hàm load và hiển thị dữ liệu vào các ArrayList môn học, student....
        loadData();
        showData();
    }

    private void initComponents() {
        //tạo menu
        menuBar = new JMenuBar();
        fileMenu = new JMenu("File");
        editMenu = new JMenu("Edit");
        exitMenuItem = new JMenuItem("Exit");

        fileMenu.add(exitMenuItem);
        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        setJMenuBar(menuBar);

        tabbedPane = new JTabbedPane();
        subjectPanel = new JPanel();
        studentPanel = new JPanel();
        registrationPanel = new JPanel();
        coursePanel = new JPanel();

        initSubjectPanel(); //tạo panel chi tiết cho tab môn học
        initStudentPanel();
        initRegistrationPanel();
        initCoursePanel();

        tabbedPane.add("QUẢN LÝ MÔN HỘC", subjectPanel);
        tabbedPane.add("QUẢN LÝ SINH VIÊN", studentPanel);
        tabbedPane.add("QUẢN LÝ ĐĂNG KÝ", registrationPanel);
        tabbedPane.add("PHÂN LỚP HỌC", coursePanel);

        this.add(tabbedPane);
    }

    //dùng BorderLayout để chia panel 3 khu vực: top, center, bottom
    //khu vực top dùng tiếp GridLayout để chia thành 1 hàng 2 cột panel
    //trên top chia tiêp 2 hàng 2 cột ở bên trái và 2 hàng 1 cột ổ bên phải
    private void initSubjectPanel() {
        subjectPanel = new JPanel(new BorderLayout());

        //phan top
        JPanel topPanel = new JPanel(new GridLayout(1, 2, 15, 0));

        //bên trái của top
        JPanel sortSubjectPanel = new JPanel(new GridLayout(2, 2));
        sortSubjectPanel.setBorder(new TitledBorder(BorderFactory
                .createEtchedBorder(), "Sắp xếp môn học"));
        rbSortSubjectByNumOfLessonDESC = new JRadioButton("Số tiết giảm dần");
        rbSortSubjectByNameDESC = new JRadioButton("Tên môn học z-a");
        rbSortSubjectByNumOfLessonASC = new JRadioButton("Số tiết tăng dần");
        rbSortSubjectByNameASC = new JRadioButton("Tên môn học a-z");

        //them radioButton vao ben trai cua top
        sortSubjectPanel.add(rbSortSubjectByNumOfLessonDESC);
        sortSubjectPanel.add(rbSortSubjectByNameDESC);
        sortSubjectPanel.add(rbSortSubjectByNumOfLessonASC);
        sortSubjectPanel.add(rbSortSubjectByNameASC);

        //button group cho ben trai cua top
        sortSubjectButtonGroup = new ButtonGroup();
        sortSubjectButtonGroup.add(rbSortSubjectByNumOfLessonDESC);
        sortSubjectButtonGroup.add(rbSortSubjectByNameDESC);
        sortSubjectButtonGroup.add(rbSortSubjectByNumOfLessonASC);
        sortSubjectButtonGroup.add(rbSortSubjectByNameASC);

        //ben phai cua top
        JPanel searchSubjectPanel = new JPanel(new GridLayout(2, 1));
        searchSubjectPanel.setBorder(new TitledBorder(BorderFactory
                .createEtchedBorder(), "Tìm kiếm môn học"));

        JPanel searchSubjectNamePanel = 
                new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel searchSubjectNumberOfLessonPanel = 
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        rbSearchByName = new JRadioButton("Theo tên gần đúng");
        rbSearchByLesson = new JRadioButton("Theo số tiết học");

        searchSubjectButtonGroup = new ButtonGroup();
        searchSubjectButtonGroup.add(rbSearchByName);
        searchSubjectButtonGroup.add(rbSearchByLesson);

        txtSearchSubjectByName = new JTextField(20);
        lbFrom = new JLabel("From");
        txtSearchSubjectByLessonFrom = new JTextField(5);
        lbTo = new JLabel("To");
        txtSearchSubjectByLessonTo = new JTextField(5);
        btnSearchSubject = new JButton("Tìm");

        //them vao panel con cua ben phai
        searchSubjectNamePanel.add(rbSearchByName);
        searchSubjectNamePanel.add(txtSearchSubjectByName);

        searchSubjectNumberOfLessonPanel.add(rbSearchByLesson);
        searchSubjectNumberOfLessonPanel.add(lbFrom);
        searchSubjectNumberOfLessonPanel.add(txtSearchSubjectByLessonFrom);
        searchSubjectNumberOfLessonPanel.add(lbTo);
        searchSubjectNumberOfLessonPanel.add(txtSearchSubjectByLessonTo);
        searchSubjectNumberOfLessonPanel.add(btnSearchSubject);

        //them 2 panel vao ben phai cua top
        searchSubjectPanel.add(searchSubjectNamePanel);
        searchSubjectPanel.add(searchSubjectNumberOfLessonPanel);

        //them 2 panel vao topPanel
        topPanel.add(sortSubjectPanel);
        topPanel.add(searchSubjectPanel);

        //phan bottom
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

        btnRefreshSubject = new JButton("Làm mới");
        btnAddSubject = new JButton("Thêm mới môn học");
        btnEditSubject = new JButton("Chỉnh sửa môn học");
        btnDeleteSubject = new JButton("Xóa môn học");

        //them vao phan duoi
        bottomPanel.add(btnRefreshSubject);
        bottomPanel.add(btnAddSubject);
        bottomPanel.add(btnEditSubject);
        bottomPanel.add(btnDeleteSubject);

        //them panel vao tab môn học
        subjectPanel.add(topPanel, BorderLayout.NORTH);
        subjectPanel.add(bottomPanel, BorderLayout.SOUTH);

        //phần center để tạo bảng
        String columnNames[] = {"Mã môn học", "Tên môn học", 
            "Tổng số tiết học", "Loại môn học"};
        modelSubject = new DefaultTableModel(columnNames, 0);
        tblSubject = new JTable(modelSubject);

        JScrollPane scrollPane = new JScrollPane(tblSubject); //dùng để hiện thị tên cột.
        subjectPanel.add(scrollPane, BorderLayout.CENTER);
    }

    //đăng ký hành động cho các nút khi được nhấn
    private void addEventListeners() {
        exitMenuItem.addActionListener(e -> System.exit(0));

        btnAddSubject.addActionListener(e -> showAddSubjectDialog());
        btnDeleteSubject.addActionListener(e -> removeSubject());
        btnEditSubject.addActionListener(e -> editSubject());

        rbSortSubjectByNameASC.addActionListener(e -> 
                sortSubject(rbSortSubjectByNameASC));
        rbSortSubjectByNameDESC.addActionListener(e -> 
                sortSubject(rbSortSubjectByNameDESC));
        rbSortSubjectByNumOfLessonASC.addActionListener(e -> 
                sortSubject(rbSortSubjectByNumOfLessonASC));
        rbSortSubjectByNumOfLessonDESC.addActionListener(e -> 
                sortSubject(rbSortSubjectByNumOfLessonDESC));

        btnSearchSubject.addActionListener(e -> searchSubjects());
        btnRefreshSubject.addActionListener(e -> refreshSubjects());

        btnAddStudent.addActionListener(e -> showAddStudentDialog());
        btnEditStudent.addActionListener(e -> showEditStudentDialog());
        btnDeleteStudent.addActionListener(e -> removeStudent());
        btnRefreshStudent.addActionListener(e -> refreshStudents());

        rbSortStudentByNameASC.addActionListener(e -> 
                sortStudent(rbSortStudentByNameASC));
        rbSortStudentByNameDESC.addActionListener(e -> 
                sortStudent(rbSortStudentByNameDESC));
        rbSortStudentByStudentIdASC.addActionListener(e -> 
                sortStudent(rbSortStudentByStudentIdASC));
        btnSearchStudent.addActionListener(e -> searchStudents());

        btnAddReg.addActionListener(e -> showAddRegisteringDialog());
        btnDeleteReg.addActionListener(e -> removeReg());
        comboRegSort.addActionListener(e -> sortRegistering());
        btnRegSearch.addActionListener(e -> searchRegistering());
        btnRefreshReg.addActionListener(e -> refreshResgistering());

        btnCreateCourse.addActionListener(e -> createClass());
    }

    private AddSubjectDialog addSubjectDialog;

    private void showAddSubjectDialog() {
        addSubjectDialog = new AddSubjectDialog(this, true); //true để hiện thị chính giữa HomeFrm
        addSubjectDialog.setVisible(true);
    }

    //Bên AddsubjectFrm sẽ gọi lại phương thức này
    public void addSubjectCallback(Subject subject) {
        subjects.add(subject); // 1. Thêm vào danh sách trong bộ nhớ
        showSubject(subject);     // 2. Cập nhật lại bảng trên giao diện
        saveData(DataController.SUBJECT); //lưu dữ liệu nhập vào file để tắt chương trình khi bật lại vẫn còn dữ liệu
    }

    // Phương thức để hiển thị toàn bộ dữ liệu từ list lên bảng
    public void showSubject(Subject subject) {

        Object[] row = new Object[]{
            subject.getId(), subject.getName(),
            subject.getNumOfLesson(), subject.getKind()
        };
        modelSubject.addRow(row);
    }

    //tải dữ liệu từ file vào ArrayList môn học, sinh viên, ....
    private void loadData() {
        subjects = dataController
                .<Subject>readDataFromFile(DataController.SUBJECT_FILE);
        editSubjectId();

        students = dataController
                .<Student>readDataFromFile(DataController.STUDENT_FILE);

        registerings = dataController
                .<Registering>readDataFromFile(DataController.REGISTERING_FILE);
    }

    private void showData() {
        showSubjects();
        showStudents();
        showRegisterings();
    }

    //hiện thị toàn bộ Arraylist môn học
    private void showSubjects() {
        modelSubject.setRowCount(0); //xoa toàn bộ du lieu cũ trong table

        //hiển thị lại dữ liệu
        for (Subject subject : subjects) {
            showSubject(subject);
        }
    }

    private void saveData(int choice) {
        switch (choice) {
            case DataController.SUBJECT:
                dataController.<Subject>writeToFile(subjects, 
                        DataController.SUBJECT_FILE);
                break;
            case DataController.STUDENT:
                dataController.<Student>writeToFile(students, 
                        DataController.STUDENT_FILE);
                break;
            case DataController.REGISTERING:
                dataController.<Registering>writeToFile(registerings, 
                        DataController.REGISTERING_FILE);
                break;
        }
    }

    //sau khi bật chương trình thì mã số sv luôn luôn là 100000 nên cần hàm này
    private void editSubjectId() {
        int maxId = Subject.getsId();
        for (Subject subject : subjects) {
            if (subject.getId() > maxId) {
                maxId = subject.getId();
            }
        }
        Subject.setsId(maxId + 1);
    }

    private void removeSubject() {
        int selectedIndex = tblSubject.getSelectedRow();
        if (selectedIndex > -1) {
            String msg = "Bạn có chắc chắn muốn xóa";
            int confirm = JOptionPane.showConfirmDialog(rootPane, msg);
            if (confirm == JOptionPane.OK_OPTION) {
                subjects.remove(selectedIndex);
                modelSubject.removeRow(selectedIndex);
                dataController.<Subject>writeToFile(subjects, 
                        DataController.SUBJECT_FILE);
            }
        } else {
            String msg = "Chọn một môn để xóa";
            showDialogMessage(msg);
        }
    }

    private void showDialogMessage(String msg) {
        JOptionPane.showMessageDialog(rootPane, msg);
    }

    private void editSubject() {
        int selectedIndex = tblSubject.getSelectedRow();
        if (selectedIndex > -1) {
            Subject subject = subjects.get(selectedIndex);
            EditSubjectDialog editSubjectDialog
                    = new EditSubjectDialog(this, rootPaneCheckingEnabled, subject);
            editSubjectDialog.setVisible(true);
        } else {
            String msg = "Chọn một môn chỉnh sửa";
            showDialogMessage(msg);
        }
    }

    public void editSubjectCallback(Subject subject) {
        int index = subjects.indexOf(subject);
        subjects.set(index, subject);
        modelSubject.removeRow(index);
        Object[] row = new Object[]{
            subject.getId(), subject.getName(),
            subject.getNumOfLesson(), subject.getKind()
        };
        modelSubject.insertRow(index, row);
        saveData(DataController.SUBJECT);
    }

    private void sortSubject(Object obj) {

        if (obj.equals(rbSortSubjectByNumOfLessonASC)) {
            dataController.sortSubjectByNumOfLessonASC(subjects);
        } else if (obj.equals(rbSortSubjectByNumOfLessonDESC)) {
            dataController.sortSubjectByNumOfLessonDESC(subjects);
        } else if (obj.equals(rbSortSubjectByNameASC)) {
            dataController.sortSubjectByNameASC(subjects);
        } else if (obj.equals(rbSortSubjectByNameDESC)) {
            dataController.sortSubjectByNameDESC(subjects);
        }
        showSubjects();
    }

    private void searchSubjects() {
        loadData();
        
        if (rbSearchByName.isSelected()) {
            String key = txtSearchSubjectByName.getText();
            if (key.isEmpty()) {
                String msg = "Vui lòng nhập tên môn học cần tìm kiếm";
                showDialogMessage(msg);
            } else {
                ArrayList<Subject> result = dataController
                        .searchSubjectByName(subjects, key);
                subjects.clear();
                subjects.addAll(result);
                if (subjects.size() < 1) {
                    String msg = "không tìm thấy kết quả";
                    showDialogMessage(msg);
                } else {
                    String msg = "Tìm thấy " + subjects.size() + " kết quả";
                    showDialogMessage(msg);
                    showSubjects();
                }
            }
        } else if (rbSearchByLesson.isSelected()) {
            String fromValString = txtSearchSubjectByLessonFrom.getText();
            String toValString = txtSearchSubjectByLessonTo.getText();
            if (!fromValString.isEmpty() && !toValString.isEmpty()) {
                int toValue = Integer.parseInt(toValString);
                int fromValue = Integer.parseInt(fromValString);
                ArrayList<Subject> result = dataController
                        .searchSubjectByLessonRange(subjects, fromValue, toValue);
                subjects.clear();
                subjects.addAll(result);
                if (subjects.size() < 1) {
                    String msg = "không tìm thấy kết quả";
                    showDialogMessage(msg);
                } else {
                    String msg = "Tìm thấy " + subjects.size() + " kết quả";
                    showDialogMessage(msg);
                    showSubjects();
                }
            } else {
                String msg = "Nhập đủ thông tin để tìm kiếm";
                showDialogMessage(msg);
            }
        } else {
            String msg = "Vui lòng chọn tiêu chí tìm kiếm";
            showDialogMessage(msg);
        }
    }

    private void refreshSubjects() {
        txtSearchSubjectByName.setText("");
        txtSearchSubjectByLessonFrom.setText("");
        txtSearchSubjectByLessonTo.setText("");
        sortSubjectButtonGroup.clearSelection();
        searchSubjectButtonGroup.clearSelection();
        subjects.clear();
        subjects.addAll(dataController
                .<Subject>readDataFromFile(DataController.SUBJECT_FILE));
        showSubjects();
    }

// 
    private JRadioButton rbSortStudentByNameASC, rbSortStudentByNameDESC,
            rbSortStudentByStudentIdASC,
            rbSearchStudentByName, rbSearchStudentByStudentId, rbSearchStudentByMajor;
    private ButtonGroup sortStudentButtonGroup, searchStudentButtonGroup;
    private JButton btnRefreshStudent, btnAddStudent, btnEditStudent,
            btnDeleteStudent, btnSearchStudent;
    private JTextField txtSearchStudentByName, txtSearchStudentById;
    private JComboBox<String> comboMajor;
    private JTable tblStudent;
    private DefaultTableModel modelStudent;

    private void initStudentPanel() {
        studentPanel = new JPanel(new BorderLayout());

        //top panel
        JPanel topPanel = new JPanel(new GridLayout(1, 2, 15, 0));

        // left top panel
        JPanel sortStudentPanel = new JPanel(new GridLayout(2, 2));
        sortStudentPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Sắp xếp danh sách sinh viên"));
        rbSortStudentByNameASC = new JRadioButton("Theo tên a-z");
        rbSortStudentByNameDESC = new JRadioButton("Theo tên z-a");
        rbSortStudentByStudentIdASC = new JRadioButton("Theo mã sinh viên a-z");
        sortStudentPanel.add(rbSortStudentByNameASC);
        sortStudentPanel.add(rbSortStudentByStudentIdASC);
        sortStudentPanel.add(rbSortStudentByNameDESC);
        sortStudentButtonGroup = new ButtonGroup();
        sortStudentButtonGroup.add(rbSortStudentByNameASC);
        sortStudentButtonGroup.add(rbSortStudentByNameDESC);
        sortStudentButtonGroup.add(rbSortStudentByStudentIdASC);

        // right top panel
        JPanel searchStudentPanel = new JPanel(new GridLayout(3, 1)); // 3 hàng
        searchStudentPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Tìm kiếm sinh viên"));

        JPanel searchNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel searchIdPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel searchMajorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        rbSearchStudentByName = new JRadioButton("Theo tên gần đúng");
        rbSearchStudentByStudentId = new JRadioButton("Theo mã sinh viên");
        rbSearchStudentByMajor = new JRadioButton("Theo chuyên ngành");

        searchStudentButtonGroup = new ButtonGroup();
        searchStudentButtonGroup.add(rbSearchStudentByName);
        searchStudentButtonGroup.add(rbSearchStudentByStudentId);
        searchStudentButtonGroup.add(rbSearchStudentByMajor);

        txtSearchStudentByName = new JTextField(20);
        txtSearchStudentById = new JTextField(20);
        String[] majors = {"Công nghệ thông tin", "Điện tử", "Viễn thông",
            "Quản trị kinh doanh", "Khoa học dữ liệu"};
        comboMajor = new JComboBox<>(majors);
        btnSearchStudent = new JButton("Tìm");

        // them component 
        searchNamePanel.add(rbSearchStudentByName);
        searchNamePanel.add(txtSearchStudentByName);

        searchIdPanel.add(rbSearchStudentByStudentId);
        searchIdPanel.add(txtSearchStudentById);

        searchMajorPanel.add(rbSearchStudentByMajor);
        searchMajorPanel.add(comboMajor);

        searchStudentPanel.add(searchNamePanel);
        searchStudentPanel.add(searchIdPanel);
        searchStudentPanel.add(searchMajorPanel);

        topPanel.add(sortStudentPanel);
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(searchStudentPanel, BorderLayout.CENTER);
        rightPanel.add(btnSearchStudent, BorderLayout.EAST);
        topPanel.add(rightPanel);

        // bottom
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnRefreshStudent = new JButton("Làm mới");
        btnAddStudent = new JButton("Thêm sinh viên");
        btnEditStudent = new JButton("Sửa sinh viên");
        btnDeleteStudent = new JButton("Xóa sinh viên");
        bottomPanel.add(btnRefreshStudent);
        bottomPanel.add(btnAddStudent);
        bottomPanel.add(btnEditStudent);
        bottomPanel.add(btnDeleteStudent);

        // them panel vao tab
        studentPanel.add(topPanel, BorderLayout.NORTH);
        studentPanel.add(bottomPanel, BorderLayout.SOUTH);

        // center
        String[] columnNames = {"Mã SV", "Họ Tên", "Ngày sinh", "Địa chỉ",
            "Email", "SĐT", "Lớp", "Chuyên ngành", "Niên khóa"};
        modelStudent = new DefaultTableModel(columnNames, 0); //
        tblStudent = new JTable(modelStudent);

        JScrollPane scrollPane = new JScrollPane(tblStudent);
        studentPanel.add(scrollPane, BorderLayout.CENTER);
    }

    private void showAddStudentDialog() {
        AddStudentDialog dialog = new AddStudentDialog(this, true, students);
        dialog.setVisible(true);
    }

    public void addStudentCallback(Student student) {
        students.add(student);
        showStudent(student);
        saveData(DataController.STUDENT);
    }

    public void editStudentCallback(Student student) {
        int index = students.indexOf(student);
        students.set(index, student);
        modelStudent.removeRow(index);

        String format = "dd/MM/yyyy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        Object[] row = new Object[]{
            student.getStudentId(), student.getFullName(), dateFormat.format(student.getDob()),
            student.getAddress(), student.getEmail(), student.getPhoneNumber(),
            student.getStudentClass(), student.getMajor(), student.getSchoolYear()
        };

        modelStudent.insertRow(index, row);
        saveData(DataController.STUDENT);
    }

    public void showStudent(Student student) {
        String format = "dd/MM/yyyy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        Object[] row = new Object[]{
            student.getStudentId(), student.getFullName(), dateFormat.format(student.getDob()),
            student.getAddress(), student.getEmail(), student.getPhoneNumber(),
            student.getStudentClass(), student.getMajor(), student.getSchoolYear()
        };
        modelStudent.addRow(row);
    }

    private void showStudents() {
        modelStudent.setRowCount(0); //xoa toàn bộ du lieu cũ trong table

        //hiển thị lại dữ liệu
        for (Student student : students) {
            showStudent(student);
        }
    }

    private void showEditStudentDialog() {
        int selectedIndex = tblStudent.getSelectedRow();
        if (selectedIndex > -1) {
            Student student = students.get(selectedIndex);
            EditStudentDialog editStudentDialog = 
                    new EditStudentDialog(this, true, student);
            editStudentDialog.setVisible(true);
        } else {
            String msg = "Chọn một sinh viên để chỉnh sửa";
            showDialogMessage(msg);
        }
    }

    private void removeStudent() {
        int selectedIndex = tblStudent.getSelectedRow();
        if (selectedIndex > -1) {
            String msg = "Bạn có chắc chắn muốn xóa";
            int confirm = JOptionPane.showConfirmDialog(rootPane, msg);
            if (confirm == JOptionPane.OK_OPTION) {
                students.remove(selectedIndex);
                modelStudent.removeRow(selectedIndex);
                dataController.<Student>writeToFile(students, DataController.STUDENT_FILE);
            }
        } else {
            String msg = "Chọn một sinh viên để xóa";
            showDialogMessage(msg);
        }
    }

    private void refreshStudents() {
        txtSearchStudentById.setText("");
        txtSearchStudentByName.setText("");
        comboMajor.setSelectedIndex(0);

        sortStudentButtonGroup.clearSelection();
        searchStudentButtonGroup.clearSelection();
        students.clear();
        students.addAll(dataController
                .<Student>readDataFromFile(DataController.STUDENT_FILE));
        showStudents();
    }

    private void sortStudent(Object obj) {
        if (obj.equals(rbSortStudentByNameASC)) {
            dataController.sortStudentByNameASC(students);
        } else if (obj.equals(rbSortStudentByNameDESC)) {
            dataController.sortStudentByNameDESC(students);
        } else if (obj.equals(rbSortStudentByStudentIdASC)) {
            dataController.sortStudentByStudentIdASC(students);
        }

        showStudents();
    }

    private void searchStudents() {
        loadData();
        if (rbSearchStudentByStudentId.isSelected()) {
            String key = txtSearchStudentById.getText();
            if (key.isEmpty()) {
                String msg = "Vui lòng nhập mã sinh viên cần tìm kiếm";
                showDialogMessage(msg);
            } else {
                ArrayList<Student> result = dataController.searchStudentById(students, key);
                students.clear();
                students.addAll(result);

                checkAndShowSearchStudentResult();
            }
        } else if (rbSearchStudentByName.isSelected()) {
            String key = txtSearchStudentByName.getText();
            if (key.isEmpty()) {
                String msg = "Vui lòng nhập tên sinh viên cần tìm kiếm";
                showDialogMessage(msg);
            } else {
                ArrayList<Student> result = dataController.searchStudentByName(students, key);
                students.clear();
                students.addAll(result);

                checkAndShowSearchStudentResult();
            }
        } else if (rbSearchStudentByMajor.isSelected()) {
            String key = comboMajor.getSelectedItem().toString();
            if (key.isEmpty()) {
                String msg = "Vui lòng chọn chuyên ngành để tìm kiếm sinh viên";
                showDialogMessage(msg);
            } else {
                ArrayList<Student> result = dataController.searchStudentByMajor(students, key);
                students.clear();
                students.addAll(result);
                checkAndShowSearchStudentResult();

            }
        } else {
            String msg = "Vui lòng chọn tiêu chí tìm kiếm";
            showDialogMessage(msg);
        }
    }

    private void checkAndShowSearchStudentResult() {
        if (students.size() < 1) {
            String msg = "không tìm thấy kết quả";
            showDialogMessage(msg);
        } else {
            String msg = "Tìm thấy " + students.size() + " kết quả";
            showDialogMessage(msg);
            showStudents();
        }
    }

    private JComboBox<String> comboRegSort;
    private JRadioButton rbRegSearchByStudentName, rbRegSearchByTime;
    private ButtonGroup searchRegButtonGroup;
    private JTextField txtRegSearchStudentName, txtRegSearchFromDate, txtRegSearchToDate;
    private JButton btnRegSearch;
    private JTable tblRegistering;
    private DefaultTableModel modelRegistering;
    private JButton btnRefreshReg, btnAddReg, btnDeleteReg;

    private void initRegistrationPanel() {
        registrationPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(1, 2, 15, 0));

        JPanel sortPanel = new JPanel(new GridLayout(1, 1)); // Chỉ cần 1 hàng
        sortPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Sắp xếp bảng đăng ký"));

        JPanel sortContentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sortContentPanel.add(new JLabel("Sắp xếp theo:"));
        String[] sortOptions = {"Tên sinh viên a-z", "Tên sinh viên z-a",
            "Thời gian đăng ký sớm-muộn", "Thời gian đăng ký muộn-sớm"};
        comboRegSort = new JComboBox<>(sortOptions);
        sortContentPanel.add(comboRegSort);
        sortPanel.add(sortContentPanel); // Thêm panel chứa nội dung vào

        JPanel searchPanel = new JPanel(new GridLayout(2, 1));
        searchPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Tìm kiếm bảng đăng ký"));

        JPanel searchByNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel searchByTimePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        rbRegSearchByStudentName = new JRadioButton("Theo tên sinh viên:");
        rbRegSearchByTime = new JRadioButton("Theo thời gian đăng ký:");

        searchRegButtonGroup = new ButtonGroup();
        searchRegButtonGroup.add(rbRegSearchByStudentName);
        searchRegButtonGroup.add(rbRegSearchByTime);

        txtRegSearchStudentName = new JTextField(20);
        txtRegSearchFromDate = new JTextField(8);
        txtRegSearchToDate = new JTextField(8);
        btnRegSearch = new JButton("Tìm");

        searchByNamePanel.add(rbRegSearchByStudentName);
        searchByNamePanel.add(txtRegSearchStudentName);

        searchByTimePanel.add(rbRegSearchByTime);
        searchByTimePanel.add(new JLabel("Từ:"));
        searchByTimePanel.add(txtRegSearchFromDate);
        searchByTimePanel.add(new JLabel("Đến:"));
        searchByTimePanel.add(txtRegSearchToDate);
        searchByTimePanel.add(btnRegSearch); // Nút Tìm đặt ở cuối cùng

        searchPanel.add(searchByNamePanel);
        searchPanel.add(searchByTimePanel);

        topPanel.add(sortPanel);
        topPanel.add(searchPanel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnRefreshReg = new JButton("Làm mới");
        btnAddReg = new JButton("Thêm đăng ký");
        btnDeleteReg = new JButton("Xóa đăng ký");
        bottomPanel.add(btnRefreshReg);
        bottomPanel.add(btnAddReg);
        bottomPanel.add(btnDeleteReg);

        String[] columnNames = {"Mã sinh viên", "Tên sinh viên", "Lớp",
            "Mã môn", "Tên môn", "Thời gian đăng ký"};
        modelRegistering = new DefaultTableModel(columnNames, 0);
        tblRegistering = new JTable(modelRegistering);
        JScrollPane scrollPane = new JScrollPane(tblRegistering);

        registrationPanel.add(topPanel, BorderLayout.NORTH);
        registrationPanel.add(scrollPane, BorderLayout.CENTER);
        registrationPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    private void showAddRegisteringDialog() {
        AddRegisteringDialog dialog = new AddRegisteringDialog(this, true,
                students, subjects, registerings);
        dialog.setVisible(true);
    }

    public void addRegisteringCallback(Registering registering) {
        registerings.add(registering); // 1. Thêm vào danh sách trong bộ nhớ
        showRegistering(registering);     // 2. Cập nhật lại bảng trên giao diện
        saveData(DataController.REGISTERING); //lưu dữ liệu nhập vào file để tắt chương trình khi bật lại vẫn còn dữ liệu
    }

    public void showRegistering(Registering r) {

        Object[] row = new Object[]{
            r.getStudent().getStudentId(), r.getStudent().getFullName(),
            r.getStudent().getMajor(), r.getSubject().getId(),
            r.getSubject().getName(),
            simpleDateFormat.format(r.getRegistedDate())
        };
        modelRegistering.addRow(row);
    }

    private void showRegisterings() {
        modelRegistering.setRowCount(0); //xoa toàn bộ du lieu cũ trong table

        //hiển thị lại dữ liệu
        for (Registering registering : registerings) {
            showRegistering(registering);
        }
    }

    private void removeReg() {
        int selectedIndex = tblRegistering.getSelectedRow();
        if (selectedIndex > -1) {
            String msg = "Bạn có chắc chắn muốn xóa";
            int confirm = JOptionPane.showConfirmDialog(rootPane, msg);
            if (confirm == JOptionPane.OK_OPTION) {
                registerings.remove(selectedIndex);
                modelRegistering.removeRow(selectedIndex);
                dataController.<Registering>writeToFile(registerings, DataController.REGISTERING_FILE);
            }
        } else {
            String msg = "Chọn một bảng đăng ký để xóa";
            showDialogMessage(msg);
        }
    }

    private void sortRegistering() {
        int option = comboRegSort.getSelectedIndex();
        switch (option) {
            case 0:
                dataController.sortRegisteringByStudentNameAZ(registerings);
                break;
            case 1:
                dataController.sortRegisteringByStudentNameZA(registerings);
                break;
            case 2:
                dataController.sortRegisteringByRegisterTimeEL(registerings);
                break;
            case 3:
                dataController.sortRegisteringByRegisterTimeLE(registerings);
                break;
        }
        showRegisterings();
    }

    private void searchRegistering() {
        reloadRegistering();
        ArrayList<Registering> copyList = new ArrayList<>(registerings);
        if (rbRegSearchByStudentName.isSelected()) {
            String name = txtRegSearchStudentName.getText().trim();
            if (name.isEmpty()) {
                String msg = "Vui lòng nhập tên sinh viên để tìm kiếm";
                showDialogMessage(msg);
            } else {
                registerings.clear();
                registerings.addAll(dataController
                        .searchReByStudentName(copyList, name));
                showRegisterings();
                String msg = "Tìm tháy" + registerings.size() + " kết quả";
                showDialogMessage(msg);
            }
        } else if (rbRegSearchByTime.isSelected()) {
            String fromStr = txtRegSearchFromDate.getText().trim();
            String toStr = txtRegSearchToDate.getText().trim();
            if (fromStr.isEmpty() || toStr.isEmpty()) {
                String msg = "Nhập thông tin đầy đủ";
                showDialogMessage(msg);
            } else {
                String format = "dd/MM/yyyy";
                var dateFormat = new SimpleDateFormat(format);
                try {
                    Date fromDate = dateFormat.parse(fromStr);
                    Date toDate = dateFormat.parse(toStr);
                    registerings.clear();
                    registerings.addAll(dataController
                            .searchReByRegisterTime(copyList, fromDate, toDate));

                    String msg = "Tìm tháy" + registerings.size() + " kết quả";
                    showDialogMessage(msg);
                    showRegisterings();
                } catch (ParseException ex) {
                    String msg = "Nhập đúng định dạng dd/MM/yyyy";
                }
            }
        } else {
            String msg = "Vui lòng chọn phương thức trước khi nhấn tìm kiếm";
            showDialogMessage(msg);
        }
    }

    private void reloadRegistering() {
        registerings.clear();
        registerings.addAll(dataController
                .readDataFromFile(DataController.REGISTERING_FILE));
    }

    private void refreshResgistering() {
        txtRegSearchFromDate.setText("");
        txtRegSearchToDate.setText("");
        txtRegSearchStudentName.setText("");

        comboRegSort.setSelectedIndex(0);
        searchRegButtonGroup.clearSelection();
        reloadRegistering();
    }

    private JButton btnCreateCourse;
    private JTable tbCourse;
    private DefaultTableModel modelCourse;

    private void initCoursePanel() {
        coursePanel = new JPanel(new BorderLayout());
        coursePanel.setBorder(new EmptyBorder(10, 10, 10, 10)); 

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnCreateCourse = new JButton("Lập danh sách lớp");
        topPanel.add(btnCreateCourse);

        String[] columnNames = {"Lớp học phần", "Mã sinh viên", "Tên sinh viên",
            "Lớp sinh viên", "Mã môn", "Tên môn", "Thời gian đăng ký"};
        modelCourse = new DefaultTableModel(columnNames, 0); // Bảng trống
        tbCourse = new JTable(modelCourse);

        JScrollPane scrollPane = new JScrollPane(tbCourse);

        coursePanel.add(topPanel, BorderLayout.NORTH);
        coursePanel.add(scrollPane, BorderLayout.CENTER);
    }

    private void createClass() {
        dataController.sortRegisteringByRegisterTimeEL(registerings);
        courses = new ArrayList<Course>(dataController
                .createCourse(registerings, subjects));
        showCourses();
    }

    private void showCourses() {
        String emptyStr = " ";
        modelCourse.setRowCount(0);
        String format = "dd/MM/yyyy HH:mm:ss";
        var dateFormat = new SimpleDateFormat(format);

        for (Course course : courses) {
            for (var r : course.getRegisterings()) {
                Object[] row = new Object[]{
                    course.getName(), r.getStudent().getStudentId(),
                    r.getStudent().getFullName(), r.getStudent().getMajor(),
                    r.getSubject().getId(), r.getSubject().getName(),
                    simpleDateFormat.format(r.getRegistedDate())
                };
                modelCourse.addRow(row);
            }
            var row = new Object[]{emptyStr, emptyStr, emptyStr,
                emptyStr, emptyStr, emptyStr, emptyStr};
            modelCourse.addRow(row);
        }
    }
}
