import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class OperatorButton extends javax.swing.JButton
{
    public OperatorButton(int button, final MemCalc curr)
    {
	super("");
	
	if(button==0)
	{
	    setText("\u00f7");    // division sign
	}
	else if(button==1)
	{
	    setText("\u00d7");    // multiply sign
	}
	else if(button==2)
	{
	    setText("-");
	}
	else if(button==3)
	{
	    setText("+");
	}
	else if(button==4)
	{
	    setText("\u00b1");
	}
	else if(button==5)
	{
	    setText("=");
	}
	else if(button==6)
	{
	    setText("%");
	}
	addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		curr.operatorPressed(getText());
	}});
    }
    
    public String getOperator()
    {
	String temp=super.getText();
	if(temp=="\u00f7") return "\\";
	if(temp=="\u00d7") return "*";
	if(temp=="\u00b1") return "+/-";
	else return temp;
    }
}
