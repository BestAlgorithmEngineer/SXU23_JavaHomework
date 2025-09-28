package 学生管理系统;

/**
 * ArrayUtils类，提供数组操作的静态方法。
 */
public class ArrayUtils {

    /**
     * 根据学号在Student数组中查找学生的索引。
     *
     * @param students  学生数组
     * @param studentId 要查找的学号
     * @param count     当前数组中的有效学生数量
     * @return 如果找到，返回学生在数组中的索引；否则返回-1。
     */
    public static int findIndexByStudentId(Student[] students, String studentId, int count) {
        for (int i = 0; i < count; i++) {
            if (students[i] != null && students[i].getStudentId().equals(studentId)) {
                return i;
            }
        }
        return -1; // 未找到
    }
}