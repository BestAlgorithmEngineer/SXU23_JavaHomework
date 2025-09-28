package 学生管理系统;

import java.util.Scanner;

/**
 * StudentView类，负责显示界面和处理用户交互。
 */
public class StudentView {
    // 创建一个最大容量为10的学生数组
    private Student[] students = new Student[10];
    // 用于接收用户输入的Scanner对象
    private Scanner scanner = new Scanner(System.in);
    // 记录当前学生数量
    private int count = 0;

    /**
     * 启动方法，显示主菜单并循环等待用户操作。
     */
    public void start() {
        while (true) {
            System.out.println("\n------学生管理系统------");
            System.out.println("1. 添加学生信息");
            System.out.println("2. 修改学生信息");
            System.out.println("3. 删除学生信息");
            System.out.println("4. 查看学生信息");
            System.out.println("5. 退出系统");
            System.out.print("请选择(1-5): ");


            int choice = scanner.nextInt();
            scanner.nextLine(); // 消费换行符

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    findAllStudent();
                    break;
                case 5:
                    System.out.println("感谢使用学生管理系统!");
                    return; // 退出循环和方法
                default:
                    System.out.println("选择错误，请重新输入！");
            }
        }
    }

    /**
     * 添加新的学生信息。
     */
    private void addStudent() {
        if (count >= students.length) {
            System.out.println("系统容量已满，无法添加新学生！");
            return;
        }

        System.out.println("请输入学号:");
        String studentId = scanner.nextLine();
        System.out.println("请输入学生姓名:");
        String name = scanner.nextLine();
        System.out.println("请输入学生年龄:");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("请输入学生性别:");
        String gender = scanner.nextLine();
        System.out.println("请输入学生专业:");
        String major = scanner.nextLine();

        Student newStudent = new Student(studentId, name, age, gender, major);
        students[count] = newStudent;
        count++;
        System.out.println("添加学生信息成功!!");
    }

    /**
     * 查询并显示所有学生信息。
     */
    private void findAllStudent() {
        if (count == 0) {
            System.out.println("当前系统为空，没有学生信息!");
            return;
        }

        System.out.println("学号\t\t姓名\t\t年龄\t\t性别\t\t专业");
        for (int i = 0; i < count; i++) {
            System.out.println(students[i]);
        }
    }

    /**
     * 根据学号修改学生信息。
     */
    private void updateStudent() {
        System.out.println("请输入要修改的学生的学号:");
        String studentId = scanner.nextLine();

        int index = ArrayUtils.findIndexByStudentId(students, studentId, count);

        if (index == -1) {
            System.out.println("未找到该学号的学生信息！");
            return;
        }

        System.out.println("请输入修改后的学生姓名:");
        String name = scanner.nextLine();
        System.out.println("请输入修改后的学生年龄:");
        int age = scanner.nextInt();
        scanner.nextLine(); // 消费换行符
        System.out.println("请输入修改后的学生性别:");
        String gender = scanner.nextLine();
        System.out.println("请输入修改后的学生专业:");
        String major = scanner.nextLine();

        students[index].setName(name);
        students[index].setAge(age);
        students[index].setGender(gender);
        students[index].setMajor(major);

        System.out.println("修改学生信息成功!");
    }

    /**
     * 根据学号删除学生信息。
     */
    private void deleteStudent() {
        System.out.println("请输入要删除的学生的学号:");
        String studentId = scanner.nextLine();

        int index = ArrayUtils.findIndexByStudentId(students, studentId, count);

        if (index == -1) {
            System.out.println("未找到该学号的学生信息！");
            return;
        }

// 将删除点之后的元素前移一位
        for (int i = index; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
// 将最后一个有效元素置为null，并减少计数
        students[count - 1] = null;
        count--;

        System.out.println("删除学生信息成功!");
    }
}