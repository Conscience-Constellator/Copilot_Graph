package Util;

import CC.$.$Q.$Point;
import CC.$.Q$Q.Point1$1;
import java.util.List;

public class BAsd_On_Num
{
	public static <Item_Typ,Rsult_Typ>Rsult_Typ BAsd_On_Div_By_1(List<Item_Typ> List,
																   $Point<				 Rsult_Typ> O  ,
																 Point1$1<	   Item_Typ ,Rsult_Typ> I  ,
																 Point1$1<List<Item_Typ>,Rsult_Typ> Mul)
	{
		return switch(List.size())
		{
			case 0 ->  O.$Point  (				 );
			case 1 ->  I.Point1$1(List.getFirst());
			default->Mul.Point1$1(List			 );
		};
	}
	public static <Item_Typ,Rsult_Typ>Rsult_Typ BAsd_On_Is_0(List<Item_Typ> List,
															 Point1$1<List<Item_Typ>,Rsult_Typ>  O,
															 Point1$1<List<Item_Typ>,Rsult_Typ> No)
	{
		return (List.isEmpty())?O.Point1$1(List):
							   No.Point1$1(List);
	}
	public static <Item_Typ,Rsult_Typ>Rsult_Typ BAsd_On_Is_1(List<Item_Typ> List,
															 Point1$1<	   Item_Typ ,Rsult_Typ> I ,
															 Point1$1<List<Item_Typ>,Rsult_Typ> No)
	{
		return (List.size()==1)?I.Point1$1(List.getFirst()):
							   No.Point1$1(List);
	}
	public static <Item_Typ,Rsult_Typ>Rsult_Typ BAsd_On_Is_Mul(List<Item_Typ> List,
															   Point1$1<List<Item_Typ>,Rsult_Typ> Mul,
															   Point1$1<List<Item_Typ>,Rsult_Typ> No )
	{
		return (List.size() >1)?Mul.Point1$1(List):
								 No.Point1$1(List);
	}
}