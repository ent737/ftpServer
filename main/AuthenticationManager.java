package main;
import java.io.*;
import java.util.HashMap;
import java.util.HashSet;

public class AuthenticationManager 
{
    private final HashMap<String, String> userDatabase = new HashMap<>(); 
    private final HashSet<String> adminIPs = new HashSet<>();

    public int isAuthenticated(String clientIP, BufferedReader in, PrintWriter out) throws IOException 
    {
        final String admin_username = "admin";
        final String admin_password = "admin";

        if (userDatabase.containsKey(clientIP)) 
        {
            out.println(" Username required.");
            String username = in.readLine();
            out.println(" Password required.");
            String password = in.readLine();

            String stored = userDatabase.get(clientIP);
            if (stored != null && stored.equals(username + ":" + password))
            {
                boolean isAdmin = adminIPs.contains(clientIP) || (admin_username.equals(username) && admin_password.equals(password));
                if (isAdmin)
                {
                    out.println(" Welcome Admin! You are now logged in.");
                    return 1;
                }
                return 0;
            }
            else 
            {
                out.println(" Invalid username or password.");
                return -1; 
            }
        } 
        else 
        {
            out.println("Welcome! Please register to continue.");
            out.println(" Enter a username:");
            String username = in.readLine();

            out.println(" Enter a password:");
            String password = in.readLine();

            userDatabase.put(clientIP, username + ":" + password);

            boolean isAdmin = admin_username.equals(username) && admin_password.equals(password);
            if (isAdmin)
            {
                adminIPs.add(clientIP);
                out.println(" Welcome Admin! You are now logged in.");
                return 1;
            }

            out.println(" Registration successful. You are now logged in.");
            return 0; 
        }
    }
}
