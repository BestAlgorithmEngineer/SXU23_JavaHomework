package 图书管理系统;

/**
 * ArrayUtils类，提供数组操作的静态方法。
 */
public class ArrayUtils {

    /**
     * 根据书号在Book数组中查找图书的索引。
     *
     * @param books  图书数组
     * @param bookId 要查找的书号
     * @param count  当前数组中的有效图书数量
     * @return 如果找到，返回图书在数组中的索引；否则返回-1。
     */
    public static int findIndexByBookId(Book[] books, String bookId, int count) {
        for (int i = 0; i < count; i++) {
            if (books[i] != null && books[i].getBookId().equals(bookId)) {
                return i;
            }
        }
        return -1; // 未找到
    }
}