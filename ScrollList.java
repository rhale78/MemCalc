import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class ScrollList extends javax.swing.JList
{
    protected javax.swing.JScrollPane scroll;
    protected java.util.Vector data;
    
    public ScrollList(java.util.Vector info)
    {
	super(info);
	data=new Vector();
	data=info;
	setListData(data);
	setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
	scroll=new javax.swing.JScrollPane(this);
    }
    
    public ScrollList()
    {
	super();
    }
    public JScrollPane getObject()
    {
	return scroll;
    }
}
