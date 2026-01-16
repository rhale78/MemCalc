import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class ClearButton extends javax.swing.JButton
{
    public ClearButton(int button, final MemCalc curr)
    {
	super("");
	
	if(button==0)
	{
	    setText("CE");
	    //setMnemonic ("E");
	}
	else if(button==1)
	{
	    setText("C");
	    //setMnemonic ("C");
	}
	addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		curr.clearPressed(getText());
	}});
    }
}
