package book.pck;

import library.pack.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.pack.Catalog;

public class CatalogDAO {

    public List<Catalog> getCatalog(String catalog) throws SQLException {

        try {

            List<Catalog> list = new ArrayList<>();
            Connection conn = DBConnection.getConnection();

            PreparedStatement pstat
                    = conn.prepareStatement("SELECT * FROM " + catalog);

            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {

                Catalog cat = new Catalog() {};
                cat.setId(rs.getInt("id"));
                cat.setDescription(rs.getString("description"));

                list.add(cat);
            }

            return list;
}
            catch (SQLException ex) {
                ex.printStackTrace();
                    return new ArrayList<>();
}
        }
    }

