package model.pack;

public class Book {

    private int id;
    private String Title;
    private int Category;
    private int Year;
    private int Writer;
    private String ImageUrl;

    // nuevos campos para mostrar los nombres en la tabla
    private String categoryName;
    private String yearName;
    private String writerName;

    public Book() {

    }

    public Book(String _title, int _category, int _year, int _writer, String _imageUrl) {
        this.Title = _title;
        this.Category = _category;
        this.Year = _year;
        this.Writer = _writer;
        this.ImageUrl = _imageUrl;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return Title;
    }

    public int getCategory() {
        return Category;
    }

    public int getYear() {
        return Year;
    }

    public int getWriter() {
        return Writer;
    }

    public String getImageUrl() {
        return ImageUrl;
    }

    // getters de los nombres (para mostrar en pantalla)
    public String getCategoryName() {
        return categoryName;
    }

    public String getYearName() {
        return yearName;
    }

    public String getWriterName() {
        return writerName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.Title = title;
    }

    public int setCategory(int category) {
        return this.Category = category;
    }

    public int setYear(int year) {
        return this.Year = year;
    }

    public int setWriter(int writer) {
        return this.Writer = writer;
    }

    public void setImageUrl(String imageUrl) {
        this.ImageUrl = imageUrl;
    }

    // setters de los nombres (para el JOIN)
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setYearName(String yearName) {
        this.yearName = yearName;
    }

    public void setWriterName(String writerName) {
        this.writerName = writerName;
    }

    public void setWritterName(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}