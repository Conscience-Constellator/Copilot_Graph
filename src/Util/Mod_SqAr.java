package Util;

import CC.$.Q$.Point$;
import static CC.$.Q$.Point$.No;

public class Mod_SqAr<In_Typ>
{
	public Point$<In_Typ>
		OO,IO,
		OI,II;
	public void Set(
		Point$<In_Typ> OO,Point$<In_Typ> IO,
		Point$<In_Typ> OI,Point$<In_Typ> II)
	{
		this.OO=OO;this.IO=IO;
		this.OI=OI;this.II=II;
	}
		public void Set(
							  Point$<In_Typ> IO,
			Point$<In_Typ> OI,Point$<In_Typ> II)
		{
			Set(
				No,IO,
				OI,II);
		}
			public void Set(
								  Point$<In_Typ> IO,
				Point$<In_Typ> OI)
			{
				Set(
					   IO,
					OI);
			}
	public static <In_Typ>void Cal(In_Typ PR,
		Point$<In_Typ> OO,Point$<In_Typ> IO,
		Point$<In_Typ> OI,Point$<In_Typ> II,
		boolean A,boolean B)
	{
		((B)?
			(A)?II:OI:
			(A)?IO:OO
		).Point$(PR);
	}
		public void Cal(In_Typ PR,
			boolean A,boolean B)
		{
			Cal(PR,
				OO,IO,
				OI,II,
				A,B);
		}

	public Mod_SqAr(
		Point$<In_Typ> OO,Point$<In_Typ> IO,
		Point$<In_Typ> OI,Point$<In_Typ> II)
	{
		Set(
			OO,IO,
			OI,II);
	}
		public Mod_SqAr(
							  Point$<In_Typ> IO,
			Point$<In_Typ> OI,Point$<In_Typ> II)
		{
			Set(
				   IO,
				OI,II);
		}
			public Mod_SqAr(
								  Point$<In_Typ> IO,
				Point$<In_Typ> OI)
			{
				Set(
					   IO,
					OI);
			}
}
