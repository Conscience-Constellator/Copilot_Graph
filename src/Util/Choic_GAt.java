package Util;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q2$1_Grup.A2$1;
import static Util.No_Dfalt.*;

public interface Choic_GAt extends A2$1<Object,Object,Object>
{
	boolean
		Of=false,No_Bool=Of;
	char
		O_ChR='\0',No_ChR=O_ChR;
	float
		O_FlOt=0,No_FlOt=O_FlOt;
	float
		O_Dubl=0,No_Dubl=O_Dubl;
	byte
		O_Byt=(byte)0,No_Byt=O_Byt;
	short
		O_Short=(short)0,No_Short=O_Short;
	int
		O_Int=0,No_Int=O_Int;
	long
		O_Long=0,No_Long=O_Long;
	Object
		Nul=null,No_Point=Nul;
	interface Choic_Or
	extends Choic_GAt
	{}
	Choic_Or
		Or_A=new Choic_Or()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Bool2$1(
				boolean A,
				boolean B)
			{
				return
					Of_Dfalt(A,
					Of_Dfalt(B,Of));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public char ChR2$1(
				char A,
				char B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_ChR));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public float FlOt2$1(
				float A,
				float B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_FlOt));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public double Dubl2$1(
				double A,
				double B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_Dubl));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public byte Byt2$1(
				byte A,
				byte B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_Byt));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public short Short2$1(
				short A,
				short B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_Short));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public int Int2$1(
				int A,
				int B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_Int));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public long Long2$1(
				long A,
				long B)
			{
				return
					O_Dfalt(A,
					O_Dfalt(B,O_Long));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
			public Object Point2$1(
				Object A,
				Object B)
			{
				return
					Nul_Dfalt(A,
					Nul_Dfalt(B,null));
			}
		},
		Or_B=new Choic_Or()
		{
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public boolean Bool2$1(
				boolean A,
				boolean B)
			{
				return
					Of_Dfalt(B,
					Of_Dfalt(A,Of));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public char ChR2$1(
				char A,
				char B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_ChR));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public float FlOt2$1(
				float A,
				float B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_FlOt));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public double Dubl2$1(
				double A,
				double B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_Dubl));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public byte Byt2$1(
				byte A,
				byte B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_Byt));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public short Short2$1(
				short A,
				short B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_Short));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public int Int2$1(
				int A,
				int B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_Int));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public long Long2$1(
				long A,
				long B)
			{
				return
					O_Dfalt(B,
					O_Dfalt(A,O_Long));
			}
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
			public Object Point2$1(
				Object A,
				Object B)
			{
				return
					Nul_Dfalt(B,
					Nul_Dfalt(A,null));
			}
		};
	//</editor-fold>
}