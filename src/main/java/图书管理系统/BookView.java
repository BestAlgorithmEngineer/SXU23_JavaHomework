package 图书管理系统;

import java.util.Scanner;

/**
 * BookView类，负责显示界面和处理用户交互。
 */
public class BookView {
    // 创建一个最大容量为10的图书数组
    private Book[] books = new Book[10];
    // 用于接收用户输入的Scanner对象
    private Scanner scanner = new Scanner(System.in);
    // 记录当前图书数量
    private int count = 0;

    /**
     * 启动方法，显示主菜单并循环等待用户操作。
     */
    public void start() {
        while (true) {
            System.out.println("\n------图书管理系统------");
            System.out.println("1. 添加图书信息");
            System.out.println("2. 修改图书信息");
            System.out.println("3. 删除图书信息");
            System.out.println("4. 查看图书信息");
            System.out.println("5. 退出系统");
            System.out.print("请选择(1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 消费换行符

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    updateBook();
                    break;
                case 3:
                    deleteBook();
                    break;
                case 4:
                    findAllBook();
                    break;
                case 5:
                    System.out.println("感谢使用图书管理系统!");
                    return; // 退出循环和方法
                default:
                    System.out.println("选择错误，请重新输入！");
            }
        }
    }

    /**
     * 添加新的图书信息。
     */
    private void addBook() {
        if (count >= books.length) {
            System.out.println("库存已满，无法添加新图书！");
            return;
        }

        System.out.println("请输入书号:");
        String bookId = scanner.nextLine();
        System.out.println("请输入书名:");
        String bookName = scanner.nextLine();
        System.out.println("请输入作者:");
        String author = scanner.nextLine();
        System.out.println("请输入出版社:");
        String publisher = scanner.nextLine();
        System.out.println("请输入价格:");
        double price = scanner.nextDouble();
        scanner.nextLine();

        Book newBook = new Book(bookId, bookName, author, publisher, price);
        books[count] = newBook;
        count++;
        System.out.println("添加图书信息成功!!");
    }

    /**
     * 查询并显示所有图书信息。
     */
    private void findAllBook() {
        if (count == 0) {
            System.out.println("当前图书馆为空，没有图书信息!");
            return;
        }

        System.out.println("书号\t\t书名\t\t作者\t\t出版社\t\t价格");
        for (int i = 0; i < count; i++) {
            System.out.println(books[i]);
        }
    }

    /**
     * 根据书号修改图书信息。
     */
    private void updateBook() {
        System.out.println("请输入要修改的图书的书号:");
        String bookId = scanner.nextLine();

        int index = ArrayUtils.findIndexByBookId(books, bookId, count);

        if (index == -1) {
            System.out.println("未找到该书号的图书信息！");
            return;
        }

        System.out.println("请输入修改后的书名:");
        String bookName = scanner.nextLine();
        System.out.println("请输入修改后的作者:");
        String author = scanner.nextLine();
        System.out.println("请输入修改后的出版社:");
        String publisher = scanner.nextLine();
        System.out.println("请输入修改后的价格:");
        double price = scanner.nextDouble();
        scanner.nextLine();

        books[index].setBookName(bookName);
        books[index].setAuthor(author);
        books[index].setPublisher(publisher);
        books[index].setPrice(price);

        System.out.println("修改图书信息成功!");
    }

    /**
     * 根据书号删除图书信息。
     */
    private void deleteBook() {
        System.out.println("请输入要删除的图书的书号:");
        String bookId = scanner.nextLine();

        int index = ArrayUtils.findIndexByBookId(books, bookId, count);

        if (index == -1) {
            System.out.println("未找到该书号的图书信息！");
            return;
        }

// 将删除点之后的元素前移一位
        for (int i = index; i < count - 1; i++) {
            books[i] = books[i + 1];
        }
// 将最后一个有效元素置为null，并减少计数
        books[count - 1] = null;
        count--;

        System.out.println("删除图书信息成功!");
    }
}