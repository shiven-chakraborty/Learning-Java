import java.io.*;

class Copying
{
    public static void main(String[] args) 
    {
        FileInputStream infile = null;
        FileOutputStream outfile = null;
        
        byte ReadByte;
        try
        {
            infile = new FileInputStream("in.dat");
            outfile = new FileOutputStream("out.dat");

            do
            {
                ReadByte = (byte) infile.read();
                outfile.write(ReadByte);
            }
            while (ReadByte != -1);
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found");
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
        finally
        {
            try
            {
                infile.close();
                outfile.close();
            }
            catch (IOException e) {}
        }
    }
}