package com.eureka.stocks.sorting;

import com.eureka.stocks.VO.SubSectorVO;

import java.util.Comparator;

/**
 * Compartor which order a listof subsectors by subsector name desceniding
 */
public class SubSectorNameComprator  implements Comparator<SubSectorVO> {

    @Override
    public int compare(SubSectorVO o1, SubSectorVO o2) {
        return o1.getSubSectorName().compareTo(o2.getSubSectorName());
    }
}
