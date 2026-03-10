package model.pack;

public class Books {

    private String Title;
    private int Category;
    private int Year;
    private int Writer;
    private String ImageUrl;

    public Books(String _title, int _category, int _year, int _writer, String _imageUrl) {

        this.Title = _title;
        this.Category = _category;
        this.Year = _year;
        this.Writer = _writer;
        this.ImageUrl = _imageUrl;
    }
}