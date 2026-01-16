import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class  DividerCell {
	public int row1, row2, column1, column2;
	public int align;
	DividerCell(int r1,int r2,int c1,int c2) {
		row1 = r1; row2 = r2; column1 = c1; column2 = c2;
	}
	public void dump() {
		System.out.println("Cell= "+row1+"-"+row2+" , "+column1+"-"+column2
			+" aln="+align);
	}
}


