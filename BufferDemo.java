import java.io.*;
class BufferDemo
{
	public static void main(String args[])throws IOException
	{
		//write
		BufferedWriter bw= new BufferedWriter(new FileWriter("sample.txt"));
		bw.write("hello sample file");
		bw.newLine();
		bw.Write("Buffered Writer Class");
		bw.close();
		System.out.println("Text is written in the sample.txt");
		//Read
		BufferedReader br= new BufferedReader(new FileReader(FileName));
		String line;
		System.out.println("Reading from file:");
		while ((line = reader.readLine()) != null) {
			System.out.println(line);
		}
		reader.close();
	}
}