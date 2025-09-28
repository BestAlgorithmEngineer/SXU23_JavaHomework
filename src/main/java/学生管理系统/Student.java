package 学生管理系统;

/**
 * Student类，一个标准的JavaBean，用于表示学生信息。
 */
public class Student {
    private String studentId;
    private String name;
    private int age;
    private String gender;
    private String major;

    /**
     * 默认构造函数
     */
    public Student() {
    }

    /**
     * 带有所有参数的构造函数
     *
     * @param studentId 学号
     * @param name      姓名
     * @param age       年龄
     * @param gender    性别
     * @param major     专业
     */
    public Student(String studentId, String name, int age, String gender, String major) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.major = major;
    }

//这个类的 Getter and Setter 方法

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * 重写toString方法，方便打印学生信息
     *
     * @return 格式化后的学生信息字符串
     */
    @Override
    public String toString() {
        return studentId + "\t\t" + name + "\t\t" + age + "\t\t" + gender + "\t\t" + major;
    }
}