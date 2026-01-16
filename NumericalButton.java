import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class NumericalButton extends javax.swing.JButton
{
    public NumericalButton(int button, final MemCalc curr)
    {
	super("");
	
	if(button==0)
	{
	    setText("7");
	    //setMnemonic ('7');
	}
	else if(button==1)
	{
	    setText("8");
	    //setMnemonic ('8');
	}
	else if(button==2)
	{
	    setText("9");
	    //setMnemonic ('9');
	}
	else if(button==3)
	{
	    setText("4");
	    //setMnemonic ('4');
	}
	else if (button==4)
	{
	    setText("5");
	    //setMnemonic ('5');
	}
	else if (button==5)
	{
	    setText("6");
	    //setMnemonic ('6');
	}
	else if (button==6)
	{
	    setText("1");
	    //setMnemonic ('1');
	}
	else if (button==7)
	{
	    setText("2");
	    //setMnemonic ('2');
	}
	else if (button==8)
	{
	    setText("3");
	    //setMnemonic ('3');
	}
	else if (button==9)
	{
	    setText("0");
	    //setMnemonic ('0');
	}
	
	ActionListener action=new ActionListener ()
	{
	    public void actionPerformed (ActionEvent e)
	    {
		curr.numberPressed (getText ());
	    }
	};

	addActionListener(action);
    }
    
    public String toString()
    {
	return getText();
    }
    
    
}
