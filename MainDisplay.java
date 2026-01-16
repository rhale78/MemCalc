import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class MainDisplay extends NumericSizedField implements KeyListener
{
    public static final int RIGHTAPPEND=0;
    public static final int LEFTAPPEND=1;
    
    public static final int SIZE=7;
    
    private int mode;
    
    public MainDisplay()
    {
	super("0",SIZE,SIZE);

	setEditable(true);
	
	mode=RIGHTAPPEND;
		
	addKeyListener(this);
    }
    
    public void setMode(int mde)
    {
	if(mde<RIGHTAPPEND||mde>LEFTAPPEND)
	{
	    mode=RIGHTAPPEND;
	}
	else
	{
	    mode=mde;
	}
    }
    
    public void addText(String t)
    {
	if(getText().equals("0"))
	{
	    setText(t);
	    return;
	}
	if(mode==RIGHTAPPEND)
	{
	    setText(getText()+t);
	}
	else
	{
	    setText(t+getText());
	}
    }
    
    public void setText(String txt)
    {
	if(txt.length()>SIZE)
	{
	    txt=txt.substring(0,SIZE);
	    return;
	}
	if(txt.equals("")||(txt.equals(null)))
	{
	    super.setText("0");
	}
	else
	{
	    super.setText(txt);
	}
    }
    
    public double getValue()
    {	
	if(getText().equals("")||getText().equals(null)||getText().equals(".")||getText().equals("-"))
	{
	    setText("");
	    return (double)0;
	}
	else
	{
	    boolean isChanged=false;
	    double temp=Double.parseDouble(getText());
	    double temp1=temp;
	    if(temp==0)
	    {
	    }
	    else
	    {
		if(temp>9999999||temp<-9999999)
		{
		    setText("");
		    isChanged=true;
		    temp=(double)0;
		}
		if(temp>0&&temp<1)
		{
		    if(temp<.001)
		    {
			setText("");
			isChanged=true;
			temp=(double)0;
		    }
		}
		if(temp<0&&temp>-1)
		{
		    if(temp>(-.001))
		    {
			setText("");
			isChanged=true;
			temp=(double)0;
		    }
		}
		if(isChanged==true)
		{
		    String msg="The value "+temp1+" has caused a precision overflow"+'\n';
		    msg=msg+"or underflow error.  The value has been changed to 0 to"+'\n';
		    msg=msg+"prevent further precision errors.";
		    JOptionPane.showMessageDialog(null,msg,"Precision Error",JOptionPane.ERROR_MESSAGE);
		}		
		/*
		if(temp>Double.MAX_VALUE||temp<-Double.MIN_VALUE)
		{
		    setText("");
		    temp=(double)0;
		}
		*/
	    }
	    return temp;
	}
    }
}

