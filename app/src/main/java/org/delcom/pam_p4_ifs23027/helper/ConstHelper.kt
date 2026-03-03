package org.delcom.pam_p4_ifs23027.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Plants(path = "plants"),
        PlantsAdd(path = "plants/add"),
        PlantsDetail(path = "plants/{plantId}"),
        PlantsEdit(path = "plants/{plantId}/edit"),
        
        ZamanPurba(path = "zaman_purba"),
        ZamanPurbaAddData(path = "zaman_purba/add_data"),
        DinosaurusDetail(path = "zaman_purba/dinosaurus/{dinosaurusId}"),
        TumbuhanPurbaDetail(path = "zaman_purba/tumbuhan/{tumbuhanId}"),
        BuahPurbaDetail(path = "zaman_purba/buah/{buahId}"),
    }
}
