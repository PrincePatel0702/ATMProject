
// package com.atm;

// import java.io.*;
// import javax.servlet.*;
// import javax.servlet.http.*;

// import java.sql.*;

// public class ATMServlet extends HttpServlet {

//  protected void doPost(HttpServletRequest req,
//  HttpServletResponse res) throws IOException {

//   res.setContentType("text/html");
//   PrintWriter out = res.getWriter();

//   String action = req.getParameter("action");
//   Connection con = DBConnection.getConnection();

//   try{

//   /* LOGIN */
//   if("login".equals(action)){

//    String ac = req.getParameter("account");
//    String pin = req.getParameter("pin");

//    PreparedStatement ps =
//    con.prepareStatement(
//    "select * from accounts where account_no=? and pin=?");

//    ps.setString(1,ac);
//    ps.setString(2,pin);

//    ResultSet rs = ps.executeQuery();

//    if(rs.next()){
//     req.getSession().setAttribute("ac", ac);
//     out.print("success");
//    }
//    else{
//     out.print("Invalid Account");
//    }
//   }


// //   set new account

// else if("setPin".equals(action))
// {
//    String ac = req.getParameter("account");
//    String old = req.getParameter("pin");
//    String pin = req.getParameter("newpin");
//    String type = req.getParameter("type");

//    PreparedStatement ps =
//    con.prepareStatement(
//    "select * from accounts where account_no=? and pin=?");

//    ps.setString(1,ac);
//    ps.setString(2,old);

//    ResultSet rs = ps.executeQuery();

//    if(rs.next()){
//    PreparedStatement ps1 =
//    con.prepareStatement(
//    "UPDATE accounts SET pin=? WHERE account_no=?");

//    ps1.setString(1,pin);
//    ps1.setString(2,ac);
//    ps1.executeUpdate();

//     out.print("success");
//    }
//    else{
//     out.print("account does not exists");
//    }
   
// }

//   /* DEPOSIT */
//   else if("deposit".equals(action)){

//  String ac = (String)req.getSession().getAttribute("ac");
//  double amt = Double.parseDouble(req.getParameter("amount"));

//  // get current balance first
//  PreparedStatement ps1 =
//  con.prepareStatement("select balance from accounts where account_no=?");

//  ps1.setString(1, ac);
//  ResultSet rs1 = ps1.executeQuery();

//  double bal = 0;
//  if(rs1.next()){
//   bal = rs1.getDouble("balance");
//  }

//  double newBal = bal + amt;

//  // update account
//  PreparedStatement ps2 =
//  con.prepareStatement("update accounts set balance=? where account_no=?");

//  ps2.setDouble(1, newBal);
//  ps2.setString(2, ac);
//  ps2.executeUpdate();

//  // insert transaction WITH balance
//  PreparedStatement ps3 =
//  con.prepareStatement(
//  "insert into transactions(account_no,type,amount,balance) values(?,?,?,?)");

//  ps3.setString(1, ac);
//  ps3.setString(2, "Deposit");
//  ps3.setDouble(3, amt);
//  ps3.setDouble(4, newBal);
//  ps3.executeUpdate();

//  out.print("Amount Deposited");
// }

// else if("pin".equals(action))
// {
//   String ac = (String)req.getSession().getAttribute("ac");
//   String pin = req.getParameter("pin");
//   PreparedStatement ps =
//    con.prepareStatement(
//    "select * from accounts where account_no=? and pin=?");

//    ps.setString(1,ac);
//    ps.setString(2,pin);

//    ResultSet rs = ps.executeQuery();

//    if(rs.next()){
//     req.getSession().setAttribute("ac", ac);
//     out.print("success");
//    }
//    else{
//     out.print("Invalid Account");
//    }
// }

//   /* WITHDRAW */
//   else if("withdraw".equals(action)){

//    String ac = (String)req.getSession().getAttribute("ac");
//    double amt = Double.parseDouble(req.getParameter("amount"));
//     double bal1;
//    PreparedStatement ps =
//    con.prepareStatement(
//    "select balance,account_type,monthly_withdraw from accounts where account_no=?");

//    ps.setString(1, ac);
//    ResultSet rs = ps.executeQuery();

//    if(rs.next()){

//     double bal = rs.getDouble("balance");
//     String type = rs.getString("account_type");
//     double month = rs.getDouble("monthly_withdraw");

//     double limit = "saving".equals(type) ? 20000 : 50000;

//     if(month + amt > limit){
//         out.print("Monthly Limit Exceeded");
//         return;
//     }

//     if(amt > bal){
//         out.print("Insufficient Balance");
//         return;
//     }

//     PreparedStatement ps2 =
//     con.prepareStatement(
//     "update accounts set balance=balance-?, monthly_withdraw=monthly_withdraw+? where account_no=?");

//     ps2.setDouble(1, amt);
//     ps2.setDouble(2, amt);
//     ps2.setString(3, ac);
//     ps2.executeUpdate();

//     PreparedStatement ps4 =
//    con.prepareStatement(
//    "select balance from accounts where account_no=?");

//    ps4.setString(1, ac);
//    ResultSet rs2 = ps4.executeQuery();

//    if(rs2.next()){
//     bal1 = rs2.getDouble("balance");}
//     else{
//       out.println("account not found in server!");
//       return;
//     }
    

//     PreparedStatement ps3 =
//     con.prepareStatement(
//     "insert into transactions(account_no,type,amount,balance) values(?,?,?,?)");

//     ps3.setString(1, ac);
//     ps3.setString(2, "Withdraw");
//     ps3.setDouble(3, amt);
//     ps3.setDouble(4, bal1);
//     ps3.executeUpdate();

//     out.print("Withdraw Success");
//    }
//   }

// // check balance
// else if("balance".equals(action))
// {
//     String ac = (String)req.getSession().getAttribute("ac");
//     PreparedStatement ps4 =
//    con.prepareStatement(
//    "select balance from accounts where account_no=?");

//    ps4.setString(1, ac);
//    ResultSet rs2 = ps4.executeQuery();

//    double bal1 = 0;
//    if(rs2.next()){

//     bal1 = rs2.getDouble("balance");
//     out.println("<h3>"+bal1+"</h3>");
//     }

    
// }

//   /* MINI STATEMENT */
// else if("mini".equals(action)){
//   System.out.println("Mini Action Called");

//  String ac = (String)req.getSession().getAttribute("ac");

//  if(ac == null){
//     out.print("Session Expired");
//     return;
// }

//  PreparedStatement ps =
//  con.prepareStatement(
//  "select * from transactions where account_no=? order by id desc limit 10");

//  ps.setString(1, ac);
//  ResultSet rs = ps.executeQuery();

//  while(rs.next()){

//   String type = rs.getString("type");
//   double amt = rs.getDouble("amount");
//   String date = rs.getString("tdate");
//   double bal = rs.getDouble("balance");

//   String css = type.equals("Deposit") ? "deposit" : "withdraw";
//   String sign = type.equals("Deposit") ? "+ Rs." : "- Rs.";

//   System.out.println("mini statement");

//   out.println("<div class='txn'>");

//   out.println("<div class='con'><div><b>"+type+"</b><br>");
//   out.println("Date : "+date+"<br>");
//   out.println("Bal : Rs. "+bal+"</div>");
//   out.println("<span class='"+css+"'>"+sign+amt+"</span><br></div>");

  

//   out.println("</div>");
//  }
// }

//   /* LOGOUT */
//   else if("logout".equals(action)){
//    req.getSession().invalidate();
//    out.print("logout");
//   }

//   }
//   catch(Exception e){
//    out.print(e);
//   }
//  }
// }


package com.atm;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ATMServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String action = req.getParameter("action");

        try (Connection con = DBConnection.getConnection()) {

            /* LOGIN */
            if ("login".equals(action)) {
                String ac = req.getParameter("account");
                String pin = req.getParameter("pin");

                PreparedStatement ps = con.prepareStatement(
                        "select * from accounts where account_no=? and pin=?");
                ps.setString(1, ac);
                ps.setString(2, pin);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    req.getSession().setAttribute("ac", ac);
                    out.print("success");
                } else {
                    out.print("Invalid Account");
                }
            }

            /* SET NEW PIN */
            else if ("setPin".equals(action)) {
                String ac = req.getParameter("account");
                String old = req.getParameter("pin");
                String pin = req.getParameter("newpin");
                String type = req.getParameter("type");

                PreparedStatement ps = con.prepareStatement(
                        "select * from accounts where account_no=? and pin=?");
                ps.setString(1, ac);
                ps.setString(2, old);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    PreparedStatement ps1 = con.prepareStatement(
                            "UPDATE accounts SET pin=? WHERE account_no=?");
                    ps1.setString(1, pin);
                    ps1.setString(2, ac);
                    ps1.executeUpdate();

                    out.print("success");
                } else {
                    out.print("account does not exists");
                }
            }

            /* DEPOSIT */
            else if ("deposit".equals(action)) {
                String ac = (String) req.getSession().getAttribute("ac");
                double amt = Double.parseDouble(req.getParameter("amount"));

                // Get current balance first
                PreparedStatement ps1 = con.prepareStatement(
                        "select balance from accounts where account_no=?");
                ps1.setString(1, ac);
                ResultSet rs1 = ps1.executeQuery();

                double bal = 0;
                if (rs1.next()) {
                    bal = rs1.getDouble("balance");
                }

                double newBal = bal + amt;

                // Update account
                PreparedStatement ps2 = con.prepareStatement(
                        "update accounts set balance=? where account_no=?");
                ps2.setDouble(1, newBal);
                ps2.setString(2, ac);
                ps2.executeUpdate();

                // Insert transaction WITH balance
                PreparedStatement ps3 = con.prepareStatement(
                        "insert into transactions(account_no,type,amount,balance) values(?,?,?,?)");
                ps3.setString(1, ac);
                ps3.setString(2, "Deposit");
                ps3.setDouble(3, amt);
                ps3.setDouble(4, newBal);
                ps3.executeUpdate();

                out.print("Amount Deposited");
            }

            /* VERIFY PIN */
            else if ("pin".equals(action)) {
                String ac = (String) req.getSession().getAttribute("ac");
                String pin = req.getParameter("pin");

                PreparedStatement ps = con.prepareStatement(
                        "select * from accounts where account_no=? and pin=?");
                ps.setString(1, ac);
                ps.setString(2, pin);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    req.getSession().setAttribute("ac", ac);
                    out.print("success");
                } else {
                    out.print("Invalid Account");
                }
            }

            /* WITHDRAW */
            else if ("withdraw".equals(action)) {
                String ac = (String) req.getSession().getAttribute("ac");
                double amt = Double.parseDouble(req.getParameter("amount"));
                double bal1;

                PreparedStatement ps = con.prepareStatement(
                        "select balance,account_type,monthly_withdraw from accounts where account_no=?");
                ps.setString(1, ac);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    double bal = rs.getDouble("balance");
                    String type = rs.getString("account_type");
                    double month = rs.getDouble("monthly_withdraw");

                    double limit = "saving".equals(type) ? 20000 : 50000;

                    if (month + amt > limit) {
                        out.print("Monthly Limit Exceeded");
                        return;
                    }

                    if (amt > bal) {
                        out.print("Insufficient Balance");
                        return;
                    }

                    PreparedStatement ps2 = con.prepareStatement(
                            "update accounts set balance=balance-?, monthly_withdraw=monthly_withdraw+? where account_no=?");
                    ps2.setDouble(1, amt);
                    ps2.setDouble(2, amt);
                    ps2.setString(3, ac);
                    ps2.executeUpdate();

                    PreparedStatement ps4 = con.prepareStatement(
                            "select balance from accounts where account_no=?");
                    ps4.setString(1, ac);
                    ResultSet rs2 = ps4.executeQuery();

                    if (rs2.next()) {
                        bal1 = rs2.getDouble("balance");
                    } else {
                        out.println("account not found in server!");
                        return;
                    }

                    PreparedStatement ps3 = con.prepareStatement(
                            "insert into transactions(account_no,type,amount,balance) values(?,?,?,?)");
                    ps3.setString(1, ac);
                    ps3.setString(2, "Withdraw");
                    ps3.setDouble(3, amt);
                    ps3.setDouble(4, bal1);
                    ps3.executeUpdate();

                    out.print("Withdraw Success");
                }
            }

            /* CHECK BALANCE */
            else if ("balance".equals(action)) {
                String ac = (String) req.getSession().getAttribute("ac");

                PreparedStatement ps4 = con.prepareStatement(
                        "select balance from accounts where account_no=?");
                ps4.setString(1, ac);
                ResultSet rs2 = ps4.executeQuery();

                double bal1 = 0;
                if (rs2.next()) {
                    bal1 = rs2.getDouble("balance");
                    out.println("<h3>" + bal1 + "</h3>");
                }
            }

            /* MINI STATEMENT */
            else if ("mini".equals(action)) {
                System.out.println("Mini Action Called");

                String ac = (String) req.getSession().getAttribute("ac");

                if (ac == null) {
                    out.print("Session Expired");
                    return;
                }

                PreparedStatement ps = con.prepareStatement(
                        "select * from transactions where account_no=? order by id desc limit 10");
                ps.setString(1, ac);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    String type = rs.getString("type");
                    double amt = rs.getDouble("amount");
                    String date = rs.getString("tdate");
                    double bal = rs.getDouble("balance");

                    String css = type.equals("Deposit") ? "deposit" : "withdraw";
                    String sign = type.equals("Deposit") ? "+ Rs." : "- Rs.";

                    System.out.println("mini statement");

                    out.println("<div class='txn'>");
                    out.println("<div class='con'><div><b>" + type + "</b><br>");
                    out.println("Date : " + date + "<br>");
                    out.println("Bal : Rs. " + bal + "</div>");
                    out.println("<span class='" + css + "'>" + sign + amt + "</span><br></div>");
                    out.println("</div>");
                }
            }

            /* LOGOUT */
            else if ("logout".equals(action)) {
                req.getSession().invalidate();
                out.print("logout");
            }

        } catch (Exception e) {
            out.print(e);
        }
    }
}
