import java.io.*;

class IO_Test
{
    public static void main(String[] args) {
        byte cities [] = {'D', 'e', 'l', 'h', 'i', '\n', 'L', 'o', 'n', 'd', 'o', 'n', '\n', 'M', 'u', 'm', 'b', 'a', 'i', '\n'};

        FileOutputStream outfile = null;

        try 
        {
            outfile = new FileOutputStream("city.txt");
            
            outfile.write(cities);
            outfile.close();
        } 
        
        catch (IOException ioe) 
        {
            System.out.println(ioe);
            System.exit(-1);
        }
    }
}