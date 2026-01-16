import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class MemoryEntry
{
    protected String name;
    protected double value;
    protected boolean readonly;

    public MemoryEntry()
    {
	name=new String();
	value=0;
	readonly=false;
    }
    
    public MemoryEntry(String nme)
    {
	name=new String(nme);
	value=0;
	readonly=false;
    }
    
    public MemoryEntry(String nme,double vlu)
    {
	name=new String(nme);
	value=vlu;
	readonly=false;
    }
    
    public MemoryEntry(String nme,double vlu, boolean ro)
    {
	name=new String(nme);
	value=vlu;
	readonly=ro;
    }
    
    public void setReadOnly(boolean ro)
    {
	readonly=ro;
    }
    
    public boolean getReadOnly()
    {
	return readonly;
    }
    
    public void setValue(double val)
    {
	value=val;
    }
    
    public double getValue()
    {
	String t=value+"";
	if(t.length()>7)
	{
	    t=t.substring(0,7);
	}
	value=Double.parseDouble (t);
	return value;
    }
    
    public void setName(String nme)
    {
	name=nme;
    }
    
    public String getName()
    {
	return name;
    }
    
    public String toString()
    {
	return name;
    }

    public String alltoString()
    {
	return name+"="+value+","+getReadOnly();
    }
}


