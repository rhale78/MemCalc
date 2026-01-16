import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class MemoryDialog extends JDialog
{
    protected boolean checked;
    protected SizedTextField nme;
    protected NumericSizedField val;
    protected JCheckBox ro;
    protected MemoryEntry entry;
    protected MemoryTable table;
    protected boolean replace;
    
    public MemoryDialog()
    {
	super((Frame)null,"Add Memory Entry",true);
    }
    public MemoryDialog(Frame curr)
    {
	super(curr,"Add Memory Entry",true);
    }
    public MemoryDialog(Frame curr, MemoryTable me, MemoryEntry en, boolean rep)
    {
	super(curr,"Add Memory Entry",true);
	
	table=me;
	entry=en;
	replace=rep;
	
	checked=false;
	
	Container content=getContentPane();
	DividerLayout divider=new DividerLayout();
	
	content.setLayout(divider);
	
	divider.setNextCell(0,1,0,1);
	content.add(new JLabel("Memory Name:"),"R");
	divider.setNextCell(0,1,1,2);
	nme=new SizedTextField(entry.getName(),20,20);
	content.add(nme,"LR");
	divider.setNextCell(1,2,0,1);
	content.add(new JLabel("Memory Value:"),"R");
	divider.setNextCell(1,2,1,2);
	val=new NumericSizedField(entry.getValue()+"",MainDisplay.SIZE,MainDisplay.SIZE-2);
	content.add(val,"LR");
	divider.setNextCell(2,3,0,1);
	content.add(new JLabel(""),"LR");
	ro=new JCheckBox("Read Only",entry.getReadOnly());
	divider.setNextCell(2,3,1,2);
	content.add(ro,"L");
	JButton okButton=new JButton("Ok");
	divider.setNextCell(3,4,0,1);
	content.add(okButton,"L");
	JButton cancelButton=new JButton("Cancel");
	divider.setNextCell(3,4,1,2);
	content.add(cancelButton,"R");
	
	ro.addItemListener(new ItemListener(){
	    public void itemStateChanged(ItemEvent e){
		if(e.getStateChange()==ItemEvent.DESELECTED)
		{
		    checked=false;
		}
		else if(e.getStateChange()==ItemEvent.SELECTED)
		{
		    checked=true;
		}
	    }
	});
	
	okButton.addActionListener (new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		updateEntry();
	    }
	});
	
	ActionListener close=new ActionListener(){
	    public void actionPerformed(ActionEvent e){
		dispose();
	    }
	};
	
	cancelButton.addActionListener(close);
	
	addWindowListener(new WindowAdapter(){
	    public void windowClosing(WindowEvent e){
		dispose();
	    }
	});
	

	pack();
	setVisible(true);	
    }
    
    public void updateEntry()
    {
	if(nme.getText().equals("")||nme.getText().equals(null))
	{
	    String msg="Cannot add memory."+'\n'+"Memories must be named in order to be added.";
	    JOptionPane.showMessageDialog(this,msg,"Memory Error",JOptionPane.INFORMATION_MESSAGE);
	    return;
	}
	entry.setName(nme.getText());
	double temp=val.getValue();
	boolean isChanged=false;
	
	if(temp==0)
	{
	}
	else
	{
	    if(temp>9999999||temp<-9999999)
	    {
		temp=(double)0;
		isChanged=true;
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
		if(temp<-.001)
		{
		    isChanged=true;
		    temp=(double)0;
		}
	    }
	    /*
	     if(temp>Double.MAX_VALUE||temp<-Double.MIN_VALUE)
	    {
		temp=(double)0;
		isChanged=true;
	    }
	    */
	    if(isChanged==true)
	    {
		String msg="The memory entry value "+val.getText()+" entered has caused"+'\n';
		msg=msg+"a precision overflow or underflow error."+'\n';
		msg=msg+"The value will not be added.";
		JOptionPane.showMessageDialog(this,msg,"Precision Error",JOptionPane.WARNING_MESSAGE);
		val.setText(0+"");
		return;
	    }
	}
	
	entry.setValue(temp);
	entry.setReadOnly(checked);
	if(replace==true)
	{
	    table.replaceEntry(entry);
	}
	else
	{
	    table.add(entry);
	}
	dispose();
    }
}
