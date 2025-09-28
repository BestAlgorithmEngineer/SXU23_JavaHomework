package 图书管理系统;

/**
 * Book类，一个标准的JavaBean，用于表示图书信息。
 */
public class Book {
    private String bookId;
    private String bookName;
    private String author;
    private String publisher;
    private double price;

    /**
     * 默认构造函数
     */
    public Book() {
    }

    /**
     * 带有所有参数的构造函数
     *
     * @param bookId    书号
     * @param bookName  书名
     * @param author    作者
     * @param publisher 出版社
     * @param price     价格
     */
    public Book(String bookId, String bookName, String author, String publisher, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
    }

    //这个类的 Getter and Setter 方法

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * 重写toString方法，方便打印图书信息
     *
     * @return 格式化后的图书信息字符串
     */
    @Override
    public String toString() {
        return bookId + "\t\t" + bookName + "\t\t" + author + "\t\t" + publisher + "\t\t" + price;
    }
}