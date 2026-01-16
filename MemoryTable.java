import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class MemoryTable extends ScrollList
{
    protected java.util.Vector memlist;
    protected MainDisplay Display;
    protected NumericSizedField mView;
    protected boolean hasbeenChanged;
    protected String memoryFile;
    protected boolean append;
    
    public MemoryTable(MainDisplay dis, NumericSizedField m)
    {
	super(new java.util.Vector());
	append=false;
	memlist=new java.util.Vector();
	hasbeenChanged=false;
	Display=dis;
	mView=m;
	memoryFile=new String();
	setFixedCellWidth(30);
	setListData(memlist);
    
	MouseListener mouseListener = new MouseAdapter ()
	{
	    public void mouseClicked (MouseEvent e)
	    {
		if(e.getClickCount()==1)
		{
		    int index = locationToIndex (e.getPoint ());
		    updateView();
		}
		if (e.getClickCount () == 2)
		{
		    int index = locationToIndex (e.getPoint ());
		    updateDisplay();
		}
	    }
	};
	addMouseListener (mouseListener);
	
	KeyListener keyListener=new KeyAdapter()
	{
	    public void keyReleased(KeyEvent e)
	    {
		if(e.getKeyCode()==e.VK_DOWN||e.getKeyCode()==e.VK_UP)
		{
		    updateView();
		}
	    }
	    public void keyTyped(KeyEvent e)
	    {
		if(e.getKeyChar()==e.VK_ENTER||e.getKeyChar()==(char)10)
		{
		    updateDisplay();
		}
	    }
	};
	addKeyListener(keyListener);
    }
    
    public MemoryTable(java.util.Vector mem, MainDisplay dis, NumericSizedField m)
    {
	super(mem);
	append=false;
	memlist=new java.util.Vector(mem);
	Display=dis;
	mView=m;
	hasbeenChanged=false;
	setFixedCellWidth(30);
	setListData(memlist);
	memoryFile=new String();
	
	MouseListener mouseListener = new MouseAdapter ()
	{
	    public void mouseClicked (MouseEvent e)
	    {
		if(e.getClickCount()==1)
		{
		    int index = locationToIndex (e.getPoint ());
		    updateView();
		}
		if (e.getClickCount () == 2)
		{
		    int index = locationToIndex (e.getPoint ());
		    updateDisplay();
		}
	}};
	addMouseListener (mouseListener); 
    }
    
    public void add(MemoryEntry mem)
    {
	hasbeenChanged=true;
	memlist.addElement(mem);
	setListData(memlist);
    }
    
    public double getValue()
    {
	if(getSelectedIndex()==-1)
	{
	    return (double)0;
	}
	else
	{
	    return ((MemoryEntry)(memlist.get(getSelectedIndex()))).getValue();
	}
    }
    
    public MemoryEntry getEntry()
    {
	if(getSelectedIndex()==-1)
	{
	    return null;
	}
	else
	{
	    return ((MemoryEntry)memlist.get(getSelectedIndex()));
	}
    }
    
    public void removeEntry()
    {
	hasbeenChanged=true;
	memlist.remove(getSelectedIndex());
	setListData(memlist);
    }
    
    public void clear()
    {
	if(hasbeenChanged==true)
	{
	    int t=needSave();
	    if(t==0)
	    {
		return;
	    }
	}
	hasbeenChanged=false;
	memlist.removeAllElements();
	setListData(memlist);
    }
    public void clear(boolean overide)
    {
	hasbeenChanged=false;
	memlist.removeAllElements();
	setListData(memlist);
    }
    
    public boolean hasChanged()
    {
	return hasbeenChanged;
    }
    
    public void replaceEntry(MemoryEntry e)
    {
	hasbeenChanged=true;
	int tmp=getSelectedIndex();
	if(tmp<0)
	{
	    String msg="There was a problem replacing \""+e.getName()+"\"."+'\n';
	    msg=msg+"The entry will be added instead of replaced.";
	    JOptionPane.showMessageDialog(null,msg,"Memory Replace Error",JOptionPane.INFORMATION_MESSAGE);
	    memlist.add(e);
	    return;
	}
	memlist.remove(tmp);
	memlist.add(tmp,e);
	setListData(memlist);
	setSelectedIndex(tmp);
    }
    
    public int getCount()
    {
	return memlist.size();
    }

    public void updateDisplay()
    {
	Display.setText(getValue()+"");
    }
    
    public void updateView()
    {
	MemoryEntry tmp=new MemoryEntry();
	tmp=getEntry();
	if(tmp==null)
	{
	    mView.setEditable(false);
	    return;
	}
	mView.setText(getValue()+"");
	if(tmp.getReadOnly()==true)
	{
	    mView.setEditable(false);
	}
	else
	{
	    mView.setEditable(true);
	}
    }
    
    public void setFilename(String file)
    {
	memoryFile=file;
    }
    
    public String getFilename()
    {
	if(memoryFile.equals("")||memoryFile.equals(null))
	{
	    return "";
	}
	return memoryFile;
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
	    return t+".mem";
	}
    }
    
    public int needSave()
    {
	if(hasbeenChanged==true)
	{
	    String msg="Memory entries have been modified since last save."+'\n';
	    msg=msg+"Do you wish to save?";
	    int create=JOptionPane.showConfirmDialog (null,msg,"Save Confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		if(getFilename().equals("")||getFilename().equals(null))
		{
		    saveAs();
		    return 1;
		}
		else
		{
		    save(false);
		    return 1;
		}
	    }
	    else if(create==JOptionPane.NO_OPTION)
	    {
		return 1;
	    }
	    else
	    {
		return 0;
	    }
	}
	else
	{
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
	    int temp=memlist.size();
	    //if(temp<=0&&overide==false)
	    //{
		//String msg="Cannot save an empty memory list."+'\n';
		//JOptionPane.showMessageDialog(null,msg,"Memory List Empty",JOptionPane.ERROR_MESSAGE);
		//return;
	    //}
	    
	    BufferedWriter out=new BufferedWriter(new FileWriter(file));
	    out.write("ML");
	    out.newLine();
	    out.write(temp+"");
	    out.newLine();
	
	    for(int j=0;j<temp;j++)
	    {
		MemoryEntry t=(MemoryEntry)memlist.get(j);
		out.write(t.alltoString());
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
	    String msg="Entries already exist in memory."+'\n';
	    msg=msg+"Do you wish to append this file to the"+'\n';
	    msg=msg+"memory contents?";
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
	    if(tmp.equals("ML"))
	    {
		tmp=in.readLine();
		int temp=Integer.parseInt(tmp);

		for(int j=0;j<temp;j++)
		{
		    int equ=0;
		    int com=0;
		    tmp=in.readLine();
		    equ=tmp.indexOf("=");
		    com=tmp.indexOf(",");
		    String name=tmp.substring(0,equ);
		    double value=Float.parseFloat(tmp.substring(equ+1,com));
		    String ro=tmp.substring(com+1,tmp.length());
		    if(ro.equals("true"))
		    {
			MemoryEntry t=new MemoryEntry(name,value,true);
			add(t);
		    }
		    else if(ro.equals("false"))
		    {
			MemoryEntry t=new MemoryEntry(name,value,false);
			add(t);
		    }
		}
		in.close();
	    }
	    else
	    {
		in.close();
		String msg="The file "+getExtendedFilename()+" is not a memory list"+'\n';
		msg=msg+"file.  Please try a different file."+'\n';
		msg=msg+"Try a file that has the extension .mem";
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
