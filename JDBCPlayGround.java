import java.sql.*;
import java.util.List;

public class JDBCPlayGround {
    private static final String JDBC_Url="jdbc:postgresql://endeavourtech.ddns.net:50271/StocksDB";
    private static final String USERNAME="evr_sql_app";
    private static final String PASSWORD="5LViU5pLkSjRHECec9NF4wRxxV";
    public static void main(String[] args) throws SQLException {
        //DriverManger .register driver(new OracleDriver());//This step is needed for oracle and not needed for Postgres
        Connection dbConnection =DriverManager.getConnection(JDBC_Url,USERNAME,PASSWORD);
        int neededSubSectorID=246;
        List<Integer> sectorIDList = List.of(35, 36, 41, 44);
        //getAllSectorRecords(dbConnection);
        getSubSectorRecord(dbConnection,neededSubSectorID);
        getSectordetails(dbConnection,sectorIDList);

    }
    private static  void getSectordetails(Connection dbConnection,List<Integer> sectorIDList)
    {
        String sectorQuery= """
                 select
                 sl.sector_id,
                 sl.sector_name
                 from\s
                 endeavour.sector_lookup sl\s
                 where
                 sl.sector_id in(
                """;
        String dynamicQuestions="?,".repeat((sectorIDList.size()));
        String FinalQuery=sectorQuery+dynamicQuestions.substring(0,dynamicQuestions.length()-1)+")";
        try{
           PreparedStatement preparedStatement=dbConnection.prepareStatement(FinalQuery);
            for (int i = 0; i < sectorIDList.size(); i++) {
                preparedStatement.setInt(i+1,sectorIDList.get(i));
            }
            ResultSet resultSet=preparedStatement.executeQuery();
            while(resultSet.next())
            {
                System.out.println("Sector ID "+resultSet.getInt("sector_id")+
                        " Sector_Name "+resultSet.getString("Sector_Name"));
            }
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
        finally {
            System.out.println("no matter what it will execute");
        }
    }
    private static void getSubSectorRecord(Connection dbConnection,int LookupSubsectorID)
    {
        String subSectoreQuery=
                """
                   select\s
                         sl.sector_id ,
                         sl.subsector_id ,
                         sl.subsector_name\s
                         from endeavour.subsector_lookup sl
                         where\s
                         sl.subsector_id=?
                         """;
        try{
            PreparedStatement preparedStatement= dbConnection.prepareStatement(subSectoreQuery);
           preparedStatement.setInt(1,LookupSubsectorID);
            ResultSet resultSet=preparedStatement.executeQuery();
            while (resultSet.next())
            {
                System.out.println("Sector Id  "+resultSet.getInt("sector_id")+
                        " Subsector_Id  "+resultSet.getInt("subsector_id")+
                       " SubSector_Name  "+resultSet.getString("subsector_name"));
            }

        }
        catch (Exception e)
        {
           e.printStackTrace();
        }
        finally {
            System.out.println("This code in finaally will execute no matter what");
        }

    }
    private static void getAllSectorRecords(Connection dbConnection) throws SQLException {

        String sectorQuery =
                """
                        select
                                sl.sector_id ,
                                        sl.sector_name
                                from endeavour.sector_lookup sl
                        """;
        PreparedStatement preparedStatement = dbConnection.prepareStatement(sectorQuery);//Generate from prepare connection
        ResultSet resultSet = preparedStatement.executeQuery();//Generate a resultSet from by ececuting the given query on prepared stock
        //Iterate the resultset,Each iteration of the bellow while loop represents of reading a row from the query results
        while (resultSet.next()) {

            System.out.println(("Sector Id: " + resultSet.getInt("sector_id") + "," +
                    "Sector Name:" + resultSet.getString("sector_name")));
        }
    }
    }


