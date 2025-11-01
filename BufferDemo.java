import java.io.*;
class BufferDemo{
	public static void main(String[] args)throws IOException{
		StringBuffer sb = new StringBuffer();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("enter your surname");
		String surname = br.readLine();
		System.out.println("enter your middlename");
		String middlename = br.readLine();
		System.out.println("enter your lastname");
		String lastname = br.readLine();
		sb.append(surname);
		sb.append(middlename);
		sb.append(lastname);
		System.out.println("full name:"+sb);
	}
}

		