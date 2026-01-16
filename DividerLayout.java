import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class DividerLayout implements LayoutManager {
	static public final int LEFT = 1;
	static public final int RIGHT = 2;
	static public final int WIDE = LEFT | RIGHT;
	static public final int TOP = 4;
	static public final int BOTTOM = 8;
	static public final int HIGH = TOP | BOTTOM;
	Vector cells = new Vector();
	DividerCell nextCell;
	int hGap=4, vGap=4;
	int nRow, nColumn;
	int yRow[], xColumn[];	// Preferred Locations
	static int align(String aln) {
		// Note "LRTB" would be WIDE and TALL, "" would be centered
		int val=0, nch = aln.length();
		for(int k=0;k<nch;++k)
		switch(aln.charAt(k)) {
			case 'L': val |= LEFT; break;
			case 'R': val |= RIGHT; break;
			case 'T': val |= TOP; break;
			case 'B': val |= BOTTOM; break;
			default: throw new IllegalArgumentException("Unknown Alignment");
		}
		return val;
	}
	public void setNextCell(int r1,int r2,int c1,int c2) {
		if(r2<r1 || c2<c1) throw new IllegalArgumentException("Reversed Layout Cell");
		nextCell = new DividerCell(r1,r2,c1,c2);
	}
	public void addLayoutComponent(String nm,Component cmp) { 
		nextCell.align = align(nm);
//System.out.println("aln="+nm+" val="+nextCell.align);
		cells.addElement(nextCell);
	}
	public void removeLayoutComponent(Component cmp) { }
	public Dimension minimumLayoutSize(Container target) {
		return preferredLayoutSize(target);
	}
	void dump() {
		System.out.print("yRow=");
		for(int k=0;k<=nRow;++k)
			System.out.print(yRow[k]+" ");
		System.out.println("");
		System.out.print("xCol=");
		for(int k=0;k<=nColumn;++k)
			System.out.print(xColumn[k]+" ");
		System.out.println("");
		for(int k=0;k<cells.size();++k) ((DividerCell)cells.elementAt(k)).dump();
	}
	void initializeLayout(Container target) {
		nRow = 0; nColumn = 0;
		int k,nCell = cells.size();
		DividerCell cell;
		for(k=0;k<nCell;++k) {
			cell = (DividerCell)cells.elementAt(k);
			nRow = Math.max(nRow,cell.row2);
			nColumn = Math.max(nColumn,cell.column2);
		}
		yRow = new int[nRow+1]; yRow[0] = 0;
		xColumn = new int[nColumn+1]; xColumn[0] = 0;
		int r,r1,r2,c,c1,c2,x,y;
		Dimension[] cellSz = new Dimension[nCell];
		for(k=0;k<nCell;++k) {
			Component comp = target.getComponent(k);
			cellSz[k] = comp.getPreferredSize();
		}
		for(r=1;r<=nRow;++r) {
			y = 0;
			for(k=0;k<nCell;++k) {
				cell = (DividerCell)cells.elementAt(k);
				if(cell.row2==r)
					y = Math.max(y,yRow[cell.row1]+cellSz[k].height+vGap);
			}
			yRow[r] = y;
		}
		for(c=1;c<=nColumn;++c) {
			x = 0;
			for(k=0;k<nCell;++k) {
				cell = (DividerCell)cells.elementAt(k);
				if(cell.column2==c)
					x = Math.max(x,xColumn[cell.column1]+cellSz[k].width+hGap);
			}
			xColumn[c] = x;
		}
		//dump();
	}		
	public Dimension preferredLayoutSize(Container target) {
		if(yRow==null)
			initializeLayout(target);
		return new Dimension( xColumn[nColumn]+hGap, yRow[nRow]+vGap );
	}
	public void layoutContainer(Container target) {
		int k,ncmp = target.getComponentCount();
		int[] xC = new int[nColumn+1];
		int[] yR = new int[nRow+1];
		Dimension tgtSz = target.getSize();
		int tgtW = tgtSz.width-hGap, tgtH = tgtSz.height-vGap;
		if(tgtW<0) tgtW=0;
		if(tgtH<0) tgtH=0;
		int prfW = xColumn[nColumn], prfH = yRow[nRow];
		for(k=1;k<=nColumn;++k)
			xC[k] = xColumn[k]*tgtW/prfW;
		for(k=1;k<=nRow;++k)
			yR[k] = yRow[k]*tgtH/prfH;
 //System.out.println("tgt/prf W="+tgtW+"/"+prfW+" H="+tgtH+"/"+prfH);//xxx
		if(ncmp>cells.size()) ncmp = cells.size();	// Component added w/o position
		for(k=0;k<ncmp;++k) {
			Component comp = target.getComponent(k);
			DividerCell cell = (DividerCell)cells.elementAt(k);
			int x = xC[cell.column1]+hGap, y = yR[cell.row1]+vGap;		
			int width = xC[cell.column2]-x, height = yR[cell.row2]-y;
			int wid,hgt;	// Actual component size
			Dimension prefSz = comp.getPreferredSize();
			wid = Math.min(width,prefSz.width);
			hgt = Math.min(height,prefSz.height);
			switch(cell.align&WIDE) {
				case 0: x += (width-wid)/2; break;
				case RIGHT: x += (width-wid); break;
				case WIDE: wid = width; break;
			}
			switch(cell.align&HIGH) {
				case 0: y += (height-hgt)/2; break;
				case BOTTOM: y += (height-hgt); break;
				case HIGH: hgt = height;
			}
 //System.out.println("k="+k+" "+x+" "+y+" "+wid+" "+hgt);//xxx			
			comp.setBounds(x,y,wid,hgt);
		}
	}	
}
