package Util;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q$Q.Point1$1;
import CC.Encycloped.Abs.Scal.Gom.Hyp_Vectr;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import static java.lang.Math.cos;
import static java.lang.Math.sin;
import static CC.Encycloped.Abs.Org.Syc.TXt.Num.Prep_DisplAd_Num;

public class Gom_Util
{
	public static void CalculAt_RotAtd_Axes(
		Hyp_Vectr Up,Hyp_Vectr For,Hyp_Vectr RIt,
		double   Yaw,double   Pich,double	 Rol)
	{
		double cy=cos(Yaw ),sy=sin(Yaw ),
			   cp=cos(Pich),sp=sin(Pich),
			   cr=cos(Rol ),sr=sin(Rol ),

			   //R = Ry(yaw) · Rx(pitch) · Rz(roll)
			   m00=((+cy)*cr)+(sy*sp*sr),
			   m01=((-cy)*sr)+(sy*sp*cr),
			   m02=((+sy)*cp),

			   m10=(+cp)*sr,
			   m11=(+cp)*cr,
			   m12=(-sp),

			   m20=((-sy)*cr)+(cy*sp*sr),
			   m21=((+sy)*sr)+(cy*sp*cr),
			   m22=((+cy)*cp)			;

		 Up.CalculAt(m01,m11,m21);
		For.CalculAt(m02,m12,m22);
		RIt.CalculAt(m00,m10,m20);
	}

	public static interface Dubl3$String extends Point1$1<double[],String>
	{
		String XYZ$String(double X,double Y,double Z);
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default String Point1$1(double[] XYZ)
			{return XYZ$String(XYZ[0],XYZ[1],XYZ[2]);}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default String Point1$1(LOc XYZ)
			{return XYZ$String(XYZ.Get_COrd(0),XYZ.Get_COrd(1),XYZ.Get_COrd(2));}
	}
	public static Dubl3$String LOc$String=(double X,double Y,double Z)->
										  {
											  return "X: "+Prep_DisplAd_Num(X)+
												   ", Y: "+Prep_DisplAd_Num(Y)+
												   ", Z: "+Prep_DisplAd_Num(Z);
										  },
							   ROt$String=(double X,double Y,double Z)->
										  {
											  return "Yaw: "+Prep_DisplAd_Num(X)+
												 ", Pitch: "+Prep_DisplAd_Num(Y)+
												  ", Roll: "+Prep_DisplAd_Num(Z);
										  };
}