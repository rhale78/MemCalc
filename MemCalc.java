import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class MemCalc extends JFrame
{
    protected Container content;
    protected DividerLayout divider;
           
    protected NumericalButton Number[];
    protected JButton Decimal;
    protected OperatorButton [] Operator;
    protected ClearButton [] Correction;
    protected MemoryTable Memory;
    protected TapeDisplay Tape;
    protected MainDisplay Display;
    protected JButton mAdd;
    protected JButton mDelete;
    protected JButton mUse;
    protected NumericSizedField mView;
    
    protected double register1;
    protected boolean isvalid;
    
    protected String operator;
    protected boolean opchange;
    
    protected boolean UseInitFile;
	
    protected double Version;

    protected String calcFilename;
    
    private void doInitialize()
    {
	Version=1.75;
	
	calcFilename=new String();
	
	operator=new String();
	register1=0;
	isvalid=false;
	opchange=false;
	
	content=getContentPane();
	
	divider=new DividerLayout();
	content.setLayout(divider);
	
	createGUI();
	
	UseInitFile=false;

	/*
	try
	{
	    FileInputStream input=new FileInputStream("C:\\Calculator\\MemCalc.ini");
	    input.close();
	}
	catch (IOException e)
	{
	    String msg="MemCalc initiation file not found in directory C:\\Calculator.";
	    msg=msg+'\n'+"Do you wish to create this file?";
	    int create=JOptionPane.showConfirmDialog (null,msg,"MemCalc INI Error",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		CreateInitFile();
	    }
	    else
	    {
		UseInitFile=false;
	    }
	}

	//LoadInitFile();
	*/
    }
	
    private void CreateInitFile()
    {
	DataOutputStream init;

	try
	{
	    init=new DataOutputStream(
		new BufferedOutputStream(
		new FileOutputStream("C:\\Calculator\\MemCalc.ini")));
	}
	catch(IOException e)
	{
	    String msg="MemCalc file creation error."+'\n'+e.getMessage();
	    JOptionPane.showMessageDialog(null,msg,"MemCalc File Creation Error",JOptionPane.WARNING_MESSAGE);
	    
	    UseInitFile=false;
	    return;
	}

	try
	{
	    WriteInitFile(init);
	}
	catch (IOException e)
	{
	    String msg="MemCalc file update error."+'\n'+e.getMessage();
	    JOptionPane.showMessageDialog(null,msg,"MemCalc File Update Error",JOptionPane.ERROR_MESSAGE);
	    
	    UseInitFile=false;
	    return;
	}
	
	try
	{
	    init.close();
	}
	catch (IOException e)
	{
	    //to do
	}
    }
	
    private void WriteInitFile(DataOutputStream out) throws IOException
    {
	out.writeUTF("MemCalc Version="+Version);
    }

    private void ReadInitFile(DataInputStream in) throws IOException
    {
	{
	    //String line=in.readLine();
	}

    }

    protected void createGUI()
    {
	Number=new NumericalButton[10];
	Operator=new OperatorButton[7];
	Correction=new ClearButton[2];
	
	for(int j=0;j<10;j++)
	{
	    Number[j]=new NumericalButton(j, this);  
	}
	
	Decimal=new JButton(". ");
	Decimal.addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		numberPressed(".");
	}});
	
	for(int j=0;j<7;j++)
	{
	    Operator[j]=new OperatorButton(j, this);
	}
	
	for(int j=0;j<2;j++)
	{
	    Correction[j]=new ClearButton(j, this);
	}
	
	//mView put here so MemoryTable will have access to it
	mView=new NumericSizedField("",20,6);
	mView.setEditable(false);
	mView.addKeyListener(new KeyListener(){
	    public void keyTyped(KeyEvent e)
	    {
		if(e.getKeyChar()==e.VK_ENTER||e.getKeyChar()==(char)10)
		{
		    updateMemory();
		}
	    }
	    public void keyPressed(KeyEvent e)
	    {
	    }
	    public void keyReleased(KeyEvent e)
	    {
	    }
	});
	
	Display=new MainDisplay();
	Tape=new TapeDisplay(Display);
	Memory=new MemoryTable(Display,mView);
	
	divider.setNextCell(5,6,0,4);
	content.add(Display,"LR");
	
	divider.setNextCell(0,5,0,4);
	content.add(Tape.getObject(),"LRTB");
	
	divider.setNextCell(6,7,0,1);
	content.add(Number[0],"");
	divider.setNextCell(6,7,1,2);
	content.add(Number[1],"");
	divider.setNextCell(6,7,2,3);
	content.add(Number[2],"");
	divider.setNextCell(6,7,3,4);
	content.add(Operator[0],"");
	
	divider.setNextCell(7,8,0,1);
	content.add(Number[3],"");
	divider.setNextCell(7,8,1,2);
	content.add(Number[4],"");
	divider.setNextCell(7,8,2,3);
	content.add(Number[5],"");
	divider.setNextCell(7,8,3,4);
	content.add(Operator[1],"");
	
	divider.setNextCell(8,9,0,1);
	content.add(Number[6],"");
	divider.setNextCell(8,9,1,2);
	content.add(Number[7],"");
	divider.setNextCell(8,9,2,3);
	content.add(Number[8],"");
	divider.setNextCell(8,9,3,4);
	content.add(Operator[2],"");
	
	divider.setNextCell(9,10,0,1);
	content.add(Number[9],"");
	divider.setNextCell(9,10,1,2);
	content.add(Decimal,"");
	divider.setNextCell(9,10,2,3);
	content.add(Operator[4],"");
	divider.setNextCell(9,10,3,4);
	content.add(Operator[3],"");
	
	divider.setNextCell(10,11,0,1);
	content.add(Correction[0],"");
	divider.setNextCell(10,11,1,2);
	content.add(Correction[1],"");
	divider.setNextCell(10,11,2,3);
	content.add(Operator[5],"");
	divider.setNextCell(10,11,3,4);
	content.add(Operator[6],"");
	
	JSeparator memsep=new JSeparator(JSeparator.VERTICAL);

	divider.setNextCell(0,11,4,5);
	content.add(memsep,"TB");
	
	divider.setNextCell(0,1,5,6);
	content.add(new Label("   Memory"),"");
	
	mAdd=new JButton("  Add  ");
	mDelete=new JButton("Delete");
	mUse=new JButton("   Use ");
	
	mDelete.setEnabled(false);
	mUse.setEnabled(false);
	
	mAdd.addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		memoryPressed("Add");
	}});
	mDelete.addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		memoryPressed("Delete");
	}});
	mUse.addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		memoryPressed("Use");
	}});
	
	divider.setNextCell(1,2,5,6);
	content.add(mAdd,"");
	divider.setNextCell(2,3,5,6);
	content.add(mDelete,"");
	divider.setNextCell(3,4,5,6);
	content.add(mUse,"");

	//NumericSizedField mView=new NumericSizedField("",20,20);
	
	divider.setNextCell(4,5,5,6);
	content.add(mView,"LR");
	
	divider.setNextCell(5,11,5,6);
	content.add(Memory.getObject(),"LRTB");

	addWindowListener(new WindowAdapter()
	{
	    public void windowClosing(WindowEvent e)
	    {
		doExit();
	    }
	});
	
	addMenus(this);
	
	pack();
	setVisible(true);
    }

    public MemCalc () 
    {
	super("MemCalc");

	doInitialize();
    }

    public void operatorPressed(String op)
    {
	Tape.addElement(Display.getValue()+" "+op);
	opchange=true;
	if(!(operator.equals("")||operator.equals(null)))
	{
	    double temp=0;
	    if(operator.equals("+"))
	    {
		temp=register1+Display.getValue();
	    }
	    if(operator.equals("-"))
	    {
		temp=register1-Display.getValue();
	    }
	    if(operator.equals("="))
	    {
		temp=Display.getValue();
		isvalid=false;
	    }
	    if(operator.equals("\u00d7"))
	    {
		temp=register1*Display.getValue();
	    }
	    if(operator.equals("\u00f7"))
	    {
		if(Display.getValue()==(double)0)
		{
		    opchange=false;
		    register1=0;
		    isvalid=false;
		    operator="";
		    Display.setText("");
		    String msg="Attempt to divide by zero.  Calculation canceled.";
		    JOptionPane.showMessageDialog(null,msg,"Division by Zero",JOptionPane.ERROR_MESSAGE);
		    Tape.addElement("0");
		    return;
		}
		else
		{
		    temp=register1/Display.getValue();
		}
	    }
	    if(operator.equals("\u00b1"))
	    {
		temp=-Display.getValue();
	    }
	    //this is MOD not percent!
	    if(operator.equals("%"))
	    {
		if(Display.getValue()==(double)0)
		{
		    opchange=false;
		    register1=0;
		    isvalid=false;
		    operator="";
		    Display.setText("");
		    String msg="Attempt to modulus by zero.  Calculation canceled.";
		    JOptionPane.showMessageDialog(null,msg,"Modulus by Zero",JOptionPane.ERROR_MESSAGE);
		    Tape.addElement("0");
		    return;
		}
		else
		{
		    temp=register1%Display.getValue();
		}
	    }
	    
	    temp=checkValue(temp);
	    
	    Display.setText(temp+"");
	    if(isvalid==true)
	    {
		Tape.addElement(temp+"");
	    }
	}
	else
	{
	}
	register1=Display.getValue ();
	isvalid=true;
	operator=op;
    }
    
    public void numberPressed(String op)
    {
	if (opchange==true)
	{
	    Display.setText("");
	}
	
	opchange=false;
	
	if(op.equals("."))
	{
	    int v=Display.getText().indexOf(".");
	    if(v>=0)
	    {
		return;
	    }
	}
	Display.addText(op);
    }
    
    public void clearPressed(String op)
    {
	if(op.equals("CE"))
	{
	    Display.setText("");
	}
	if(op.equals("C"))
	{
	    Display.setText("");
	    register1=0;
	    isvalid=false;
	    operator="";
	    opchange=false;
	}
    }
    
    public void memoryPressed(String op)
    {
	if(op.equals("Add"))
	{
	    MemoryEntry mem=new MemoryEntry("",Display.getValue(),false);
	    MemoryDialog mdiag=new MemoryDialog(this,Memory,mem,false);
	    int size=Memory.getCount();
	    if(size>0)
	    {
		mDelete.setEnabled(true);
		mUse.setEnabled(true);
	    }
	}
	if(op.equals("Delete"))
	{	    
	    MemoryEntry tmp=new MemoryEntry();
	    tmp=Memory.getEntry();
	    if(tmp==null)
	    {
		String msg="Cannot delete an empty selection."+'\n';
		msg=msg+"Please select a memory item to delete and";
		msg=msg+" try again.";
		JOptionPane.showMessageDialog(null,msg,"Memory Delete Error",JOptionPane.INFORMATION_MESSAGE);
		return;
	    }
	    String msg="Are you sure you wish to delete this memory entry?";
	    msg=msg+'\n'+"Memory name: "+tmp.getName()+'\n';
	    msg=msg+"Memory value: "+tmp.getValue();
	    int create=JOptionPane.showConfirmDialog (null,msg,"Delete Confirmation",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		if(tmp.getReadOnly()==true)
		{
		    msg="This entry is marked read only.";
		    msg=msg+'\n'+"Are you sure you wish to delete this entry?";
		    create=JOptionPane.showConfirmDialog (null,msg,"Read Only Delete Confirmation",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	    	    if(create==JOptionPane.YES_OPTION)
		    {
			Memory.removeEntry();
		    }
		}
		else
		{
		    Memory.removeEntry();
		}
	    }
	    if(Memory.getCount()<=0)
	    {
		mDelete.setEnabled(false);
		mUse.setEnabled(false);
	    }
	    mView.setText("");
	    mView.setEditable(false);
	    return;
	}
	if(op.equals("Use"))
	{
	    MemoryEntry tmp=new MemoryEntry();
	    tmp=Memory.getEntry();
	    if(tmp==null)
	    {
		String msg="Cannot use an empty selection."+'\n';
		msg=msg+"Please select a memory item to use and";
		msg=msg+" try again.";
		JOptionPane.showMessageDialog(null,msg,"Memory Use Error",JOptionPane.INFORMATION_MESSAGE);
		return;
	    }
	    Display.setText(tmp.getValue()+"");
	}
    }
    
    public void updateMemory()
    {
	if(mView.isEditable()==false)
	{
	    return;
	}
	
	MemoryEntry tmp=new MemoryEntry();
	tmp=Memory.getEntry();
	
	String msg="You have changed the value of \""+tmp.getName()+"\"."+'\n';
	msg=msg+"Do you wish to update this entry with these values?"+'\n';
	msg=msg+"Memory Name: "+tmp.getName()+'\n';
	msg=msg+"Memory old value:"+tmp.getValue()+'\n';
	msg=msg+"Memory new value:"+mView.getText();
	int create=JOptionPane.showConfirmDialog (null,msg,"Memory Entry Update",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	if(create==JOptionPane.YES_OPTION)
	{
	    tmp.setValue(mView.getValue());
	    Memory.replaceEntry(tmp);
	}
	else
	{
	    msg="Do you wish to change other information of \""+tmp.getName ()+"\"?"+'\n';
	    create=JOptionPane.showConfirmDialog (null,msg,"Memory Entry Update",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		MemoryDialog mdiag=new MemoryDialog(this,Memory,tmp,true);
		tmp=Memory.getEntry();
		if (tmp.getReadOnly()==true)
		{
		    mView.setEditable(false);
		}
	    }
	}
    }

    public void addMenus(JFrame curr)
    {
	ActionListener fileNew=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuFileNew(e);
	    }
	};
	
	ActionListener fileOpen=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuFileOpen(e);
	    }
	};
	
	ActionListener fileSave=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuFileSave(e);
	    }
	};
	
	ActionListener fileSaveAs=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuFileSaveAs(e);
	    }
	};
	
	ActionListener file=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuFile(e);
	    }
	};
	ActionListener memory=new ActionListener()
	{
	    public void actionPerformed(ActionEvent e)
	    {
		menuMemory(e);
	    }
	};
	ActionListener edit=new ActionListener()
	{
	    public void actionPerformed(ActionEvent e)
	    {
		menuEdit(e);
	    }
	};
	
	/*	
	ActionListener tape=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuTape(e);
	    }
	};
	ActionListener memory=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		menuMemory(e);
	    }
	};
	*/
	JMenuBar menuBar=new JMenuBar();
	
	menuBar.add(makeMenu("File",
	    new Object[] {
		makeMenu("New",
		    new Object[] {
			"Tape",
			"Memory",
			"Calculator"
		},fileNew),
		makeMenu("Open...",
		    new Object[] {
			"Tape",
			"Memory",
			"Calculator"
		},fileOpen),
		makeMenu("Save",
		    new Object[] {
			"Tape",
			"Memory",
			"Calculator"
		},fileSave),
		makeMenu("Save As...",
		    new Object[] {
			"Tape",
			"Memory",
			"Calculator"
		},fileSaveAs),
		null,
		"Exit"},file
	));
	
	menuBar.add(makeMenu("Edit",
	    new Object[] {
		"Clear Tape",
		null,
		makeMenu("Memory",
		    new Object[] {
			"Clear",
			"Edit Entry"
		},memory)},edit
	));
	
	/*
	 menuBar.add(makeMenu("Tape",
	    new Object[] {
		"Clear",
		"Open",
		"Save"
	    },tape
	));
	   
	menuBar.add(makeMenu("Memory",
	    new Object[] {
		"Clear",
		"Open",
		"Save"
	    },memory
	));
	*/
	//Version 2 Menu Bars//
	/*
	menuBar.add(makeMenu("Tape",
	    new Object[] {
		"Clear",
		null,
		"Options"
	    },tape
	));
	    
	menuBar.add(makeMenu("Memory",
	    new Object[] {
		"Clear",
		null,
		"Options"
	    },memory
	));
	
	menuBar.add(makeMenu("Options",
	    new Object[] {
		"Calculator",
		"Tape",
		"Memory"
	    },options
	));
	*/
	
	ActionListener aboutMenu=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		doAbout();
	    }
	};
	
	JMenuItem about=new JMenuItem("About");
	about.addActionListener(aboutMenu);
	
	menuBar.add(about);
	
	curr.setJMenuBar (menuBar);
    }
    
    public void menuFileNew(ActionEvent e)
    {
	String act=e.getActionCommand();
	if(act.equals("Memory"))
	{
	    mView.setText("");
	    mView.setEditable(false);
	    Memory.clear();
	    mDelete.setEnabled(false);
	    mUse.setEnabled(false);
	    Memory.setFilename("");
	}
	if(act.equals("Tape"))
	{
	    Tape.clear();
	    if(Tape.getCount()<=0)
	    {
		Tape.setFilename("");
		Display.setText("");
		register1=0;
		isvalid=false;
		operator="";
		opchange=false;
	    }
	}
	if(act.equals("Calculator"))
	{
	    int t=clear();
	    if(t==0)
	    {
		return;
	    }
	    
	    mView.setText("");
	    mView.setEditable(false);
	    Memory.clear (true);
	    mDelete.setEnabled (false);
	    mUse.setEnabled (false);
	    Memory.setFilename ("");
	    Tape.clear (true);
	    Tape.setFilename ("");
	    Display.setText ("");
	    register1=0;
	    isvalid=false;
	    operator="";
	    opchange=false;
	}
    }
    
    public void menuFileOpen(ActionEvent e)
    {
	String act=e.getActionCommand();
	if(act.equals("Memory"))
	{
	    String app=Memory.getFilename();
	    
	    Memory.open("");
	    
	    if(Memory.getCount()>0)
	    {
		mDelete.setEnabled(true);
		mUse.setEnabled(true);
	    }
	    if(Memory.getAppend()==true)
	    {
		Memory.setFilename(app);
	    }
	}
	if(act.equals("Tape"))
	{
	    String app=Tape.getFilename();
	    
	    Tape.open("");
	    
	    if(Tape.getAppend()==true)
	    {
		Tape.setFilename(app);
	    }
	}
	if(act.equals("Calculator"))
	{
	    open();
	}
    }
    
    public void menuFileSave(ActionEvent e)
    {
    	String act=e.getActionCommand();
	if(act.equals("Memory"))
	{
	    if(Memory.getCount()>0)
	    {
		Memory.save(false);
	    }
	}
	if(act.equals("Tape"))
	{
	    if(Tape.getCount()>0)
	    {
		Tape.save(false);
	    }
	}
	if(act.equals("Calculator"))
	{
	    //if(Tape.getCount()>0||Memory.getCount()>0)
	    //{
		save();
	    //}
	    //else
	    //{
		//String msg="There is nothing to save.";
		//JOptionPane.showMessageDialog(null,msg,"Null Save",JOptionPane.INFORMATION_MESSAGE);
	    //}
	}
    }
    
    public void menuFileSaveAs(ActionEvent e)
    {
	String act=e.getActionCommand();
	if(act.equals("Memory"))
	{
	    //if(Memory.getCount()>0)
	    //{
		Memory.saveAs();
	    //}
	}
	if(act.equals("Tape"))
	{
	    //if(Tape.getCount()>0)
	    //{
		Tape.saveAs();
	    //}
	}
	if(act.equals("Calculator"))
	{
	    //if(Tape.getCount()>0||Memory.getCount()>0)
	    //{
		saveAs();
	    //}
	    //else
	    //{
		//String msg="There is nothing to save.";
		//JOptionPane.showMessageDialog(null,msg,"Null Save",JOptionPane.INFORMATION_MESSAGE);
	    //}
	}
    }
    
    public void menuFile(ActionEvent e)
    {
	String act=e.getActionCommand();
	if(act.equals("Exit"))
	{
	    doExit();
	}
    }
    public void menuEdit(ActionEvent e)
    {
	String act=e.getActionCommand();
	if(act.equals("Clear Tape"))
	{
	    Tape.clear();
	    if(Tape.getCount()<=0)
	    {
		Tape.setFilename("");
		Display.setText("");
		register1=0;
		isvalid=false;
		operator="";
		opchange=false;
	    }
	}
    }
    public void menuMemory(ActionEvent e)
    {
	String act=e.getActionCommand();
	if(act.equals("Clear"))
	{
	    mView.setText("");
	    mView.setEditable(false);
	    Memory.clear();
	    if(Memory.getCount()<=0)
	    {
		mDelete.setEnabled(false);
		mUse.setEnabled(false);
		Memory.setFilename("");
	    }
	}
	if(act.equals("Edit Entry"))
	{
	    if(mView.isEditable ()==false)
	    {
		return;
	    }
	    
	    MemoryEntry tmp=new MemoryEntry ();
	    tmp=Memory.getEntry ();
	    
	    MemoryDialog mdiag=new MemoryDialog (this,Memory,tmp,true);
	    tmp=Memory.getEntry ();
	    if (tmp.getReadOnly ()==true)
	    {
		mView.setEditable (false);
	    }
	}
    }
    
    public void menuOptions(ActionEvent e)
    {
    }

    public double checkValue(double temp)
    {
	boolean isChanged=false;
	double temp1=temp;
	if(temp==0)
	{
	}
	else
	{
	    if(temp>9999999||temp<-9999999)
	    {
		isChanged=true;
		temp=(double)0;
	    }
	    if(temp>0&&temp<1)
	    {
		if(temp<.001)
		{
		    isChanged=true;
		    temp=(double)0;
		}
	    }
	    if(temp<0&&temp>-1)
	    {
		if(temp>-.001)
		{
		    isChanged=true;
		    temp=(double)0;
		}
	    }
	 
	    if(temp==-0)
	    {
		temp=0;
	    }
	    /*if(temp>Double.MAX_VALUE||temp<-Double.MIN_VALUE)
	    {
		System.out.println("here");
		isChanged=true;
		temp=(double)0;
	    }
	    */
	    String t=temp+"";
	    if(t.length()>Display.SIZE)
	    {
		t=t.substring(0,Display.SIZE);
		String msg="The value "+temp+" is too long to fit in the display."+'\n';
		msg=msg+"The number will be truncated to "+t+'\n';
		msg=msg+"Note that this may cause errors in further calculations.";
		JOptionPane.showMessageDialog(null,msg,"Truncation Warning",JOptionPane.WARNING_MESSAGE);
	    }
	    temp=Double.parseDouble (t);
	    
	    if(isChanged==true)
	    {
		String msg="The value "+temp1+" has caused a precision overflow"+'\n';
		msg=msg+"or underflow error.  The value has been changed to 0 to"+'\n';
		msg=msg+"prevent further precision errors.";
		JOptionPane.showMessageDialog(null,msg,"Precision Error",JOptionPane.ERROR_MESSAGE);
	    }
	}
	return temp;
    }
    
    public String getFilename()
    {
	if(calcFilename.equals("")||calcFilename.equals(null))
	{
	    return "";
	}
	return calcFilename;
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
	    return t+".mca";
	}
    }
    
    public void setFilename(String name)
    {
	calcFilename=name;
    }
    
    public int clear()
    {
	if(Memory.hasChanged()==true||Tape.hasChanged()==true)
	{
	    String msg="Calculator have been modified since last save."+'\n';
	    msg=msg+"Do you wish to save?";
	    int create=JOptionPane.showConfirmDialog (null,msg,"Save Confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if(create==JOptionPane.YES_OPTION)
	    {
		if(getFilename().equals("")||getFilename().equals(null))
		{
		    saveAs();
		    Memory.clear(true);
		    Tape.clear(true);
		    return 1;
		}
		else
		{
		    save();
		    Memory.clear(true);
		    Tape.clear(true);
		    return 1;
		}
	    }
	    else if(create==JOptionPane.NO_OPTION)
	    {
		Memory.clear(true);
		Tape.clear(true);
		return 1;
	    }
	    else
	    {
		return 0;
	    }
	}
	else
	{
	    Memory.clear(true);
	    Tape.clear(true);
	    return -1;
	}
    }
    
    public void open()
    {
	if(clear()==0)
	{
	    return;
	}
	    
	String file1=new String ();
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
	file1=f.getSelectedFile().toString();
	setFilename(file1);
	
	file1=getExtendedFilename();
	
	File file=new File(file1);
	
	try{
	    String tmp=new String();
	    BufferedReader in=new BufferedReader(new FileReader(file));
	    tmp=in.readLine();
	    if(tmp.equals("MC"))
	    {
		tmp=in.readLine();
		Memory.setFilename(tmp);
		Memory.open();
		if(Memory.getCount()>0)
		{
		    mDelete.setEnabled(true);
		    mUse.setEnabled(true);
		}
		tmp=in.readLine();
		Tape.setFilename(tmp);
		Tape.open();
		in.close();
	    }
	    else
	    {
		in.close();
		String msg="The file "+getExtendedFilename()+" is not a calculator"+'\n';
		msg=msg+"file.  Please try a different file."+'\n';
		msg=msg+"Try a file that has the extension .mca";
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
    }
    
    public void save()
    {
	if(getFilename().equals("")||getFilename().equals(null))
	{
	    saveAs();
	    return;
	}
	
	File file=new File(getExtendedFilename());
	
	try{
	    BufferedWriter out=new BufferedWriter(new FileWriter(file));
	    
	    out.write("MC");
	    out.newLine();
	    out.write(Memory.getExtendedFilename());
	    out.newLine();
	    out.write(Tape.getExtendedFilename());
	    out.newLine();
	    
	    out.close();
	    
	    Memory.save(true);
	    Tape.save(true);
	    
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
    
    public void saveAs()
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
	    return;
	}
	file=f.getSelectedFile().toString();
	file=file.substring(0,file.length()-4);
		
	String msg="The files will be saved as a group."+'\n'+'\n';
	msg=msg+"The calculator file will have the extension .mca"+'\n';
	setFilename(file);
	Memory.setFilename(file);
	msg=msg+"The memory file will have the extension .mem"+'\n';
	Tape.setFilename(file);
	msg=msg+"The tape file will have the extension of .tap";
	JOptionPane.showMessageDialog(null,msg,"Extension Change Notice",JOptionPane.INFORMATION_MESSAGE);
	
	save();
	return;
    }
    
    public void doAbout()
    {
	String msg="MemCalc Version "+Version+'\n';
	msg=msg+'\n';
	msg=msg+"Programmed by Randy Hale"+'\n';
	msg=msg+"User Document by Mohammed Alsaffar"+'\n';
	msg=msg+"Program Document by Randy Hale"+'\n';
	msg=msg+"Alpha Tested by Mohammed Alsaffar and Randy Hale"+'\n';
	msg=msg+'\n';
	if(UseInitFile==true)
	{
	    msg=msg+"Using calculator init file located at: C:\\Calculator\\MemCalc.ini "+'\n';
	}
	else
	{
	    msg=msg+"Using default internal init."+'\n';
	}
	msg=msg+'\n';
	msg=msg+"Current Calculator file: "+getExtendedFilename()+'\n';
	msg=msg+"Current Tape file: "+Tape.getExtendedFilename()+'\n';
	msg=msg+"Current Memory file: "+Memory.getExtendedFilename()+'\n';
	msg=msg+'\n';
	msg=msg+"Number of entries in tape: "+(Tape.getCount())+'\n';
	msg=msg+"Number of entries in memory: "+(Memory.getCount())+'\n';
	
	JOptionPane.showMessageDialog(null,msg,"About MemCalc",JOptionPane.PLAIN_MESSAGE);
    }

    public void doExit()
    {
	if(clear()==0)
	{
	    return;
	}
	System.exit(0);
    }
    
    // Code copied from Core Java 1.2 Volume 1 pg 490
    public static JMenu makeMenu(Object parent, Object[] items, Object target)
    {
	JMenu m=null;
	if(parent instanceof JMenu)
	{
	    m=(JMenu)parent;
	}
	else if(parent instanceof String)
	{
	    m=new JMenu((String)parent);
	}
	else
	{
	    return null;
	}
	
	for(int i=0;i<items.length;i++)
	{
	    if(items[i]==null)
	    {
		m.addSeparator();
	    }
	    else
	    {
		m.add(makeMenuItem(items[i],target));
	    }
	}
	return m;
    }
    
    // Code copied from Core Java 1.2 Volume 1 pg 490
    public static JMenuItem makeMenuItem(Object item, Object target)
    {
	JMenuItem r=null;
	if(item instanceof String)
	{
	    r=new JMenuItem((String)item);
	}
	else if(item instanceof JMenuItem)
	{
	    r=(JMenuItem)item;
	}
	else
	{
	    return null;
	}
	
	if(target instanceof ActionListener)
	{
	    r.addActionListener((ActionListener)target);
	}
	return r;
    }
}
