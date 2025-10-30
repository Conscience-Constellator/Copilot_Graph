package Util;

import java.awt.Graphics;

public class Graphc_Util
{
	public static void Draw_Crcl(Graphics Graphcs,int X,int Y,int X_Rad,int Y_Rad)
	{
		Graphcs.drawOval(X-X_Rad,Y-Y_Rad,X_Rad*2,Y_Rad*2);
	}
	public static void Draw_Crcl(Graphics Graphcs,int X,int Y,int Rad)
	{
		X-=Rad;
		Y-=Rad;
		Rad*=2;
		Graphcs.drawOval(X,Y,Rad,Rad);
	}
}