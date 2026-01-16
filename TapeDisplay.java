import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class TapeDisplay extends ScrollList
{
    protected java.util.Vector list;
    protected MainDisplay Display;
    protected boolean hasbeenChanged;
    protected String tapeFile;
    protected boolean append;
    
    public TapeDisplay(MainDisplay dis)
    {	
	super(new java.util.Vector());
	append=false;
	Display=dis;
	hasbeenChanged=false;
	list=new java.util.Vector();
	setListData(list);
	setFixedCellWidth (20);
	setAutoscrolls(true);
	tapeFile=new String();
	
	MouseListener mouseListener = new MouseAdapter ()
	{
	    public void mouseClicked (MouseEvent e)
	    {
		if (e.getClickCount () == 2)
		{
		    int index = locationToIndex (e.getPoint ());
		    updateDisplay();
		}
	}};
	addMouseListener (mouseListener);
    }
    
    public TapeDisplay(java.util.Vector d, MainDisplay dis)
    {
	super(d);
	append=false;
	Display=dis;
	hasbeenChanged=false;
	list=new java.util.Vector(d);
	setListData(list);
	tapeFile=new String();
	
	MouseListener mouseListener = new MouseAdapter ()
	{
	    public void mouseClicked (MouseEvent e)
	    {
		if (e.getClickCount () == 2)
		{
		    int index = locationToIndex (e.getPoint ());
		    updateDisplay();
		}
	}};
	addMouseListener (mouseListener);
    }
    
    public void addElement(Object e)
    {
	hasbeenChanged=true;
	list.addElement(e);
	setListData(list);
	int tmp=list.size()-1;
	ensureIndexIsVisible (tmp);
	setSelectedIndex(tmp);
    }
    
    public void clear()
    {
	int sav=needSave();
	if(sav==0)
	{
	    return;
	}
	list.removeAllElements();
	setListData(list);
    }    

    public void clear(boolean overide)
    {
	list.removeAllElements();
	setListData(list);
    }    
    
    public boolean hasChanged()
    {
	return hasbeenChanged;
    }
    
    public String getEntry()
    {
	if(getSelectedIndex()>=0)
	{
	    return (String)list.get(getSelectedIndex());
	}
	else
	{
	    return "";
	}
    }
    
    public double getValue()
    {
	String tmp=new String(getEntry());
	
	if(tmp.equals("")||tmp.equals(null)||tmp.equals("."))
	{
	    return (double)0;
	}
	
	int t=tmp.indexOf(" ");
	
	if(t>0)
	{
	    tmp=tmp.substring(0,t-1);
	}
	
	return Double.parseDouble(tmp);
    }
    
    public void updateDisplay()
    {
	Display.setText(getValue()+"");
    }
    
    public int getCount()
    {
	return list.size();
    }
    
    public void setFilename(String file)
    {
	tapeFile=file;
    }
    
    public String getFilename()
    {
	if(tapeFile.equals("")||tapeFile.equals(null))
	{
	    return "";
	}
	return tapeFile;
    }

    public String getExtendedFilename()
    {
	String t=getFilename();
	if(t.equals("")||t.equals(null))
	{
	    return "";
	}
	int i=t.indexOf(".");
	if(i>0)
	{
	    return t;
	}
	else
	{
	    return t+".tap";
	}
    }

    public int needSave()
    {
	if(hasbeenChanged==true)
	{
	    String msg="Tape entries have been modified since last save."+'\n';
	    msg=msg+"Do you wish to save?";
	    int create=JOptionPane.showConfirmDialog (null,msg,"Save Confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		if(getFilename().equals("")||getFilename().equals(null))
		{
		    saveAs();
		    clear(true);
		    return 1;
		}
		else
		{
		    save(false);
		    clear(true);
		    return 1;
		}
	    }
	    else if(create==JOptionPane.NO_OPTION)
	    {
		clear(true);
		return 1;
	    }
	    else
	    {
		return 0;
	    }
	}
	else
	{
	    clear(true);
	    return -1;
	}
    }
    
    public void save(boolean overide)
    {
	if(getFilename().equals("")||getFilename().equals(null))
	{
	    saveAs();
	    return;
	}
	
	File file=new File(getExtendedFilename());
	
	try{
	    int temp=list.size();
	    //if(temp<=0&&overide==false)
	    //{
		//String msg="Cannot save an empty tape list."+'\n';
		//JOptionPane.showMessageDialog(null,msg,"Tape List Empty",JOptionPane.ERROR_MESSAGE);
		//return;
	    //}
	    
	    BufferedWriter out=new BufferedWriter(new FileWriter(file));
	    out.write("TP");
	    out.newLine();
	    out.write(temp+"");
	    out.newLine();
	
	    for(int j=0;j<temp;j++)
	    {
		String t=(String)list.get(j);
		out.write(t);
		out.newLine();
	    }
	    hasbeenChanged=false;
	    out.close();
	    return;
	}
	catch(Exception e)
	{
	    String msg="There is a problem writing to the file:";
	    msg=msg+getExtendedFilename()+'\n';
	    msg=msg+"The error that occurred was: "+e.getMessage();
	    JOptionPane.showMessageDialog(null,msg,"File Write Error",JOptionPane.ERROR_MESSAGE);
	}
    }
    
    public void save(String file)
    {
	String temp=getExtendedFilename();
	setFilename(file);
	save(false);
	setFilename(temp);
    }
    
    public boolean saveAs()
    {
	String file=new String();
	JFileChooser f=new JFileChooser();
	f.setCurrentDirectory(new File("c:\\Calculator"));
	if(getFilename().equals("")||getFilename().equals(null))
	{
	}
	else
	{
	    f.setSelectedFile(new File(getExtendedFilename()));
	}
	int result=f.showSaveDialog(this);
	if(result==JFileChooser.CANCEL_OPTION)
	{
	    return false;
	}
	file=f.getSelectedFile().toString();
	setFilename(file);
	save(false);
	return true;
    }
    
    public void open()
    {
	if(getFilename().equals("")||getFilename().equals(null))
	{
	    open("");
	    return;
	}
	
	if(getCount()>0)
	{
	    String msg="Entries already exist in the tape."+'\n';
	    msg=msg+"Do you wish to append this file to the"+'\n';
	    msg=msg+"tape contents?";
	    int create=JOptionPane.showConfirmDialog (null,msg,"Append Confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		append=true;
	    }
	    else if(create==JOptionPane.NO_OPTION)
	    {
		clear(false);
	    }
	    else
	    {
		return;
	    }
	}
	
	File file=new File(getExtendedFilename());
	
	try{
	    String tmp=new String();
	    BufferedReader in=new BufferedReader(new FileReader(file));
	    tmp=in.readLine();
	    if(tmp.equals("TP"))
	    {
		tmp=in.readLine();
		int temp=Integer.parseInt(tmp);

		for(int j=0;j<temp;j++)
		{
		    //int equ=0;
		    //int com=0;
		    tmp=in.readLine();
		    addElement(tmp);
		}
		in.close();
	    }
	    else
	    {
		in.close();
		String msg="The file "+getExtendedFilename()+" is not a tape list"+'\n';
		msg=msg+"file.  Please try a different file."+'\n';
		msg=msg+"Try a file that has the extension .tap";
		JOptionPane.showMessageDialog(null,msg,"File Format Error",JOptionPane.ERROR_MESSAGE);
		setFilename("");
	    }
	}
	catch(Exception e)
	{
	    String msg="There is a problem reading from the file:";
	    msg=msg+getExtendedFilename()+'\n';
	    msg=msg+"The error that occurred was: "+e.getMessage();
	    //e.printStackTrace ();
	    JOptionPane.showMessageDialog(null,msg,"File Read Error",JOptionPane.ERROR_MESSAGE);
	    setFilename("");
	}
	hasbeenChanged=false;
    }
    
    public void open(String file)
    {
	if(file.equals("")||file.equals(null))
	{
	    file=new String ();
	    JFileChooser f=new JFileChooser ();
	    f.setCurrentDirectory (new File ("c:\\Calculator"));
	    if(getFilename().equals ("")||getFilename().equals (null))
	    {
	    }
	    else
	    {
		f.setSelectedFile (new File (getFilename ()));
	    }
	    int result=f.showOpenDialog (this);
	    if(result==JFileChooser.CANCEL_OPTION)
	    {
		return;
	    }
	    file=f.getSelectedFile().toString();
	}
	setFilename(file);
	open();
    }

    public boolean getAppend()
    {
	return append;
    }
}
