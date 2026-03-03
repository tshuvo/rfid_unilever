package com.ga.unilever.rfidscanner.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {

    // tbl_chcekBYDeptMaster
    public static final String TAB_CHECK_BY_DEPT_MASTER = "tbl_CheckByDept_Master";
    public static final String CONT_P_CBD_M = "P_CBD_M";
    public static final String CONT_P_ID = "P_ID";
    public static final String CONT_A_ID = "A_ID";
    public static final String CONT_ASSET_SAP_ID = "ASSET_SAP_ID";
    public static final String CONT_RFID = "RFID";
    public static final String CONT_LOCATION = "Location";
    public static final String CONT_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_AUDITOR_NAME = "Auditor_Name";
    public static final String CONT_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_COMMENT = "Comment";

    //tbl_checkByDeptDetail
    public static final String TAB_CHECK_BY_DEPT_DETAIL = "tbl_CheckByDept_Detail";
    public static final String CONT_P_CHECKBYDEPT_D = "P_CheckByDept_D";
    public static final String CONT_P_CHECKBYDEPT_M = "P_CheckByDept_M";
    public static final String CONT_P_IA_M = "P_IA_M";
    public static final String CONT_DETAILS_TAB_P_ID = "P_ID";
    public static final String CONT_DETAILS_TAB_A_ID = "A_ID";
    public static final String CONT_DETAILS_ASSET_SAP_ID = "ASSET_SAP_ID"; //digit?
    public static final String CONT_DETAILS_RFID = "RFID";
    public static final String CONT_DETAILS_LOCATION = "Location";
    public static final String CONT_DETAILS_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_DETAILS_AUDITOR_NAME = "Auditor_Name";
    public static final String CONT_DETAILS_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_DETAILS_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_DETAILS_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_DETAILS_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_DETAILS_COMMENT = "Comment";

    //tbl_Asset_Detail
    public static final String TAB_ASSET_DETAIL = "tbl_Asset_Detail";
    public static final String CONT_ASSET_DETAIL_A_ID = "A_ID";
    public static final String CONT_ASSET_DETAIL_CLASS = "Class";
    public static final String CONT_ASSET_DETAIL_ASSET_CLASS = "Asset_Class";
    public static final String CONT_ASSET_DETAIL_ASSET_SAP_ID = "ASSET_SAP_ID"; //int??
    public static final String CONT_ASSET_DETAIL_SERIAL_NO = "Serial_No";
    public static final String CONT_ASSET_DETAIL_QUANTITY = "quantity";
    public static final String CONT_ASSET_DETAIL_PLNT = "Plnt";
    public static final String CONT_ASSET_DETAIL_LOCATION = "Location";
    public static final String CONT_ASSET_DETAIL_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_ASSET_DETAIL_ROOM = "Room";
    public static final String CONT_ASSET_DETAIL_COMPANY = "Company";
    public static final String CONT_ASSET_DETAIL_ASSET_STATUS = "Asset_Status";
    public static final String CONT_ASSET_DETAIL_ASSET_EXISTING_STATUS = "Asset_Existing_Status";
    public static final String CONT_ASSET_DETAIL_RFID = "RFID";
    public static final String CONT_ASSET_DETAIL_A_ID_DETAILS = "A_ID_DETAILS";

    //tbl_Audit_Extarnal100_Detail
    public static final String TAB_AUDIT_EXTERNAL100_DETAIL = "tbl_Audit_External100_detail";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_P_IA100_D = "P_IA100_D";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_P_IA100_M = "P_IA100_M";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_P_IA_M = "P_IA_M";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_P_ID = "P_ID";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_A_ID = "A_ID";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_ASSET_SAP_ID = "ASSET_SAP_ID"; // digit??
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_RFID = "RFID";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_LOCATION = "Location";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_AUDIT_EXTERNAL100_DETAIL_COMMENT = "Comment";


    //tbl_Audit_Extarnal3Y_Detail
    public static final String TAB_AUDIT_EXTERNAL3Y_DETAIL = "tbl_Audit_External3Y_detail";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_P_IA100_D = "P_IA3Y_D";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_P_IA100_M = "P_IA3Y_M";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_P_IA_M = "P_IA_M";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_P_ID = "P_ID";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_A_ID = "A_ID";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_ASSET_SAP_ID = "ASSET_SAP_ID"; // digit??
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_RFID = "RFID";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_LOCATION = "Location";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_TAB_AUDIT_EXTERNAL3Y_COMMENT = "Comment";


    //tbl_Audit_Extarnal100_Master
    public static final String TAB_AUDIT_EXTERNAL100_MASTER = "tbl_Audit_External100_master";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_P_IA100_M = "P_IA100_M";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_P_ID = "P_ID";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_A_ID = "A_ID";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_ASSET_SAP_ID = "ASSET_SAP_ID"; // digit??
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_RFID = "RFID";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_LOCATION = "Location";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_AUDITOR_NAME = "Auditor_Name";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_AUDIT_EXTERNAL100_MASTER_COMMENT = "Comment";

    //tbl_Audit_Extarnal3Y_Master
    public static final String TAB_AUDIT_EXTERNAL3Y_MASTER = "tbl_Audit_External3Y_master";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_P_IA100_M = "P_IA100_M";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_P_ID = "P_ID";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_A_ID = "A_ID";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_ASSET_SAP_ID = "ASSET_SAP_ID"; // digit??
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_RFID = "RFID";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_LOCATION = "Location";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_AUDITOR_NAME = "Auditor_Name";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_AUDIT_EXTERNAL3Y_MASTER_COMMENT = "Comment";

    //tbl_Audit_Internal_Master
    public static final String TAB_AUDIT_INTERNAL_MASTER = "tbl_Audit_Internal_Master";
    public static final String CONT_AUDIT_INTERNAL_MASTER_P_IA_M = "P_IA_M";
    public static final String CONT_AUDIT_INTERNAL_MASTER_P_ID = "P_ID";
    public static final String CONT_AUDIT_INTERNAL_MASTER_A_ID = "A_ID";
    public static final String CONT_AUDIT_INTERNAL_MASTER_ASSET_SAP_ID = "ASSET_SAP_ID"; // digit??
    public static final String CONT_AUDIT_INTERNAL_MASTER_RFID = "RFID";
    public static final String CONT_AUDIT_INTERNAL_MASTER_LOCATION = "Location";
    public static final String CONT_AUDIT_INTERNAL_MASTER_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_AUDIT_INTERNAL_MASTER_AUDITOR_NAME = "Auditor_Name";
    public static final String CONT_AUDIT_INTERNAL_MASTER_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_AUDIT_INTERNAL_MASTER_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_AUDIT_INTERNAL_MASTER_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_AUDIT_INTERNAL_MASTER_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_AUDIT_INTERNAL_MASTER_COMMENT = "Comment";

    //tbl_Audit_Internal_Detail
    public static final String TAB_AUDIT_INTERNAL_DETAIL = "tbl_Audit_Internal_Detail";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_P_IA_D = "P_IA_D";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_P_IA_M = "P_IA_M";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_P_ID = "P_ID";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_A_ID = "A_ID";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_ASSET_SAP_ID = "ASSET_SAP_ID"; // digit??
    public static final String CONT_AUDIT_INTERNAL_DETAIL_RFID = "RFID";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_LOCATION = "Location";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_AUDITOR_NAME = "Auditor_Name";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_AUDIT_START_DATE = "Audit_Start_Date";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_AUDIT_END_DATE = "Audit_End_Date";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_AUDIT_EXISTANCE_STATUS = "Audit_Existance_Status";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_AUDIT_STATUS = "Audit_Status";
    public static final String CONT_AUDIT_INTERNAL_DETAIL_COMMENT = "Comment";

    //tbl_Asset_Master
    public static final String TAB_ASSET_MASTER = "tbl_Asset_Master";
    public static final String CONT_ASSET_MASTER_A_ID = "A_ID";
    public static final String CONT_ASSET_MASTER_CLASS = "Class";
    public static final String CONT_ASSET_MASTER_ASSET_CLASS = "Asset_Class";
    public static final String CONT_ASSET_MASTER_ASSET_SAP_ID = "ASSET_SAP_ID"; //int??
    public static final String CONT_ASSET_MASTER_SERIAL_NO = "Serial_No";
    public static final String CONT_ASSET_MASTER_QUANTITY = "quantity";
    public static final String CONT_ASSET_MASTER_PLNT = "Plnt";
    public static final String CONT_ASSET_MASTER_LOCATION = "Location";
    public static final String CONT_ASSET_MASTER_ASSET_LOCATION = "Asset_Location";
    public static final String CONT_ASSET_MASTER_ROOM = "Room";
    public static final String CONT_ASSET_MASTER_COMPANY = "Company";
    public static final String CONT_ASSET_MASTER_ASSET_STATUS = "Asset_Status";
    public static final String CONT_ASSET_MASTER_ASSET_EXISTING_STATUS = "Asset_Existing_Status";
    public static final String CONT_ASSET_MASTER_RFID = "RFID";

    //tbl_Plant
    public static final String TAB_PLANT = "tbl_Plant";
    public static final String CONT_PLANT_P_ID = "P_ID";
    public static final String CONT_PLANT_PLNT = "Plnt";
    public static final String CONT_PLANT_PLANT = "Plant";
    public static final String CONT_PLANT_LOCATION = "Location";
    public static final String CONT_PLANT_ASSET_LOCATION = "Asset_Location";


    public DbHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_CHECK_BY_DEPT_MASTER + " (" + CONT_P_CBD_M + " INTEGER PRIMARY KEY," + CONT_P_ID + " INTEGER," + CONT_A_ID + " INTEGER,"
                + CONT_ASSET_SAP_ID + " TEXT," + CONT_RFID + " TEXT," + CONT_LOCATION + " TEXT," + CONT_ASSET_LOCATION + " TEXT," +
                CONT_AUDITOR_NAME + " TEXT," + CONT_AUDIT_START_DATE + " DATETIME," + CONT_AUDIT_END_DATE + " DATETIME," + CONT_AUDIT_EXISTANCE_STATUS + " TEXT," + CONT_AUDIT_STATUS + " TEXT," + CONT_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_CHECK_BY_DEPT_DETAIL + " (" + CONT_P_CHECKBYDEPT_D + " INTEGER PRIMARY KEY," + CONT_P_CHECKBYDEPT_M + " INTEGER," + CONT_P_IA_M + " INTEGER," + CONT_DETAILS_TAB_P_ID + " INTEGER,"
                + CONT_DETAILS_TAB_A_ID + " INTEGER," + CONT_DETAILS_ASSET_SAP_ID + " TEXT," + CONT_DETAILS_RFID + " TEXT," + CONT_DETAILS_LOCATION + " TEXT," + CONT_DETAILS_ASSET_LOCATION + " TEXT," + CONT_DETAILS_AUDITOR_NAME +
                " TEXT," + CONT_DETAILS_AUDIT_START_DATE + " DATETIME," + CONT_DETAILS_AUDIT_END_DATE + " DATETIME," + CONT_DETAILS_AUDIT_EXISTANCE_STATUS + " TEXT," + CONT_DETAILS_AUDIT_STATUS + " TEXT," + CONT_DETAILS_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_ASSET_DETAIL + " (" + CONT_ASSET_DETAIL_A_ID + " INTEGER," + CONT_ASSET_DETAIL_CLASS + " INTEGER," + CONT_ASSET_DETAIL_ASSET_CLASS + " TEXT," + CONT_ASSET_DETAIL_ASSET_SAP_ID + " INTEGER PRIMARY KEY,"
                + CONT_ASSET_DETAIL_SERIAL_NO + " INTEGER," + CONT_ASSET_DETAIL_QUANTITY + " INTERGER," + CONT_ASSET_DETAIL_PLNT + " TEXT," + CONT_ASSET_DETAIL_LOCATION + " TEXT," + CONT_ASSET_DETAIL_ASSET_LOCATION + " TEXT," + CONT_ASSET_DETAIL_ROOM +
                " TEXT," + CONT_ASSET_DETAIL_COMPANY + " TEXT," + CONT_ASSET_DETAIL_ASSET_STATUS + " TEXT," + CONT_ASSET_DETAIL_ASSET_EXISTING_STATUS + " TEXT," + CONT_ASSET_DETAIL_RFID + " TEXT," + CONT_ASSET_DETAIL_A_ID_DETAILS + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_AUDIT_EXTERNAL100_DETAIL + " (" + CONT_AUDIT_EXTERNAL100_DETAIL_P_IA100_D + " INTEGER PRIMARY KEY," + CONT_AUDIT_EXTERNAL100_DETAIL_P_IA100_M +
                " INTEGER," + CONT_AUDIT_EXTERNAL100_DETAIL_P_IA_M + " INTEGER," + CONT_AUDIT_EXTERNAL100_DETAIL_P_ID + " INTEGER," + CONT_AUDIT_EXTERNAL100_DETAIL_A_ID + " INTEGER," + CONT_AUDIT_EXTERNAL100_DETAIL_ASSET_SAP_ID +
                " TEXT," + CONT_AUDIT_EXTERNAL100_DETAIL_RFID + " TEXT," + CONT_AUDIT_EXTERNAL100_DETAIL_LOCATION + " TEXT," + CONT_AUDIT_EXTERNAL100_DETAIL_ASSET_LOCATION + " TEXT,"
                + CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_START_DATE + " DATETIME," + CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_END_DATE + " DATETIME," + CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_EXISTANCE_STATUS + " TEXT,"
                + CONT_AUDIT_EXTERNAL100_DETAIL_AUDIT_STATUS + " TEXT," + CONT_AUDIT_EXTERNAL100_DETAIL_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_AUDIT_EXTERNAL3Y_DETAIL + " (" + CONT_TAB_AUDIT_EXTERNAL3Y_P_IA100_D + " INTEGER PRIMARY KEY," + CONT_TAB_AUDIT_EXTERNAL3Y_P_IA100_M +
                " INTEGER," + CONT_TAB_AUDIT_EXTERNAL3Y_P_IA_M + " INTEGER," + CONT_TAB_AUDIT_EXTERNAL3Y_P_ID + " INTEGER," + CONT_TAB_AUDIT_EXTERNAL3Y_A_ID + " INTEGER," + CONT_TAB_AUDIT_EXTERNAL3Y_ASSET_SAP_ID +
                " TEXT," + CONT_TAB_AUDIT_EXTERNAL3Y_RFID + " TEXT," + CONT_TAB_AUDIT_EXTERNAL3Y_LOCATION + " TEXT," + CONT_TAB_AUDIT_EXTERNAL3Y_ASSET_LOCATION + " TEXT,"
                + CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_START_DATE + " DATETIME," + CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_END_DATE + " DATETIME," + CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_EXISTANCE_STATUS + " TEXT,"
                + CONT_TAB_AUDIT_EXTERNAL3Y_AUDIT_STATUS + " TEXT," + CONT_TAB_AUDIT_EXTERNAL3Y_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_AUDIT_EXTERNAL100_MASTER + " (" + CONT_AUDIT_EXTERNAL100_MASTER_P_IA100_M + " INTEGER PRIMARY KEY," + CONT_AUDIT_EXTERNAL100_MASTER_P_ID + " INTEGER,"
                + CONT_AUDIT_EXTERNAL100_MASTER_A_ID + " INTEGER," + CONT_AUDIT_EXTERNAL100_MASTER_ASSET_SAP_ID + CONT_AUDIT_EXTERNAL100_MASTER_AUDITOR_NAME + " TEXT," +
                " TEXT," + CONT_AUDIT_EXTERNAL100_MASTER_RFID + " TEXT," + CONT_AUDIT_EXTERNAL100_MASTER_LOCATION + " TEXT," + CONT_AUDIT_EXTERNAL100_MASTER_ASSET_LOCATION + " TEXT,"
                + CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_START_DATE + " DATETIME," + CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_END_DATE + " DATETIME," + CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_EXISTANCE_STATUS + " TEXT,"
                + CONT_AUDIT_EXTERNAL100_MASTER_AUDIT_STATUS + " TEXT," + CONT_AUDIT_EXTERNAL100_MASTER_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_AUDIT_EXTERNAL3Y_MASTER + " (" + CONT_AUDIT_EXTERNAL3Y_MASTER_P_IA100_M + " INTEGER PRIMARY KEY," + CONT_AUDIT_EXTERNAL3Y_MASTER_P_ID + " INTEGER,"
                + CONT_AUDIT_EXTERNAL3Y_MASTER_A_ID + " INTEGER," + CONT_AUDIT_EXTERNAL3Y_MASTER_ASSET_SAP_ID + CONT_AUDIT_EXTERNAL3Y_MASTER_AUDITOR_NAME + " TEXT," +
                " TEXT," + CONT_AUDIT_EXTERNAL3Y_MASTER_RFID + " TEXT," + CONT_AUDIT_EXTERNAL3Y_MASTER_LOCATION + " TEXT," + CONT_AUDIT_EXTERNAL3Y_MASTER_ASSET_LOCATION + " TEXT,"
                + CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_START_DATE + " DATETIME," + CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_END_DATE + " DATETIME," + CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_EXISTANCE_STATUS + " TEXT,"
                + CONT_AUDIT_EXTERNAL3Y_MASTER_AUDIT_STATUS + " TEXT," + CONT_AUDIT_EXTERNAL3Y_MASTER_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_AUDIT_INTERNAL_MASTER + " (" + CONT_AUDIT_INTERNAL_MASTER_P_IA_M + " INTEGER PRIMARY KEY," + CONT_AUDIT_INTERNAL_MASTER_P_ID + " INTEGER,"
                + CONT_AUDIT_INTERNAL_MASTER_A_ID + " INTEGER," + CONT_AUDIT_INTERNAL_MASTER_ASSET_SAP_ID + CONT_AUDIT_INTERNAL_MASTER_AUDITOR_NAME + " TEXT," +
                " TEXT," + CONT_AUDIT_INTERNAL_MASTER_RFID + " TEXT," + CONT_AUDIT_INTERNAL_MASTER_LOCATION + " TEXT," + CONT_AUDIT_INTERNAL_MASTER_ASSET_LOCATION + " TEXT,"
                + CONT_AUDIT_INTERNAL_MASTER_AUDIT_START_DATE + " DATETIME," + CONT_AUDIT_INTERNAL_MASTER_AUDIT_END_DATE + " DATETIME," + CONT_AUDIT_INTERNAL_MASTER_AUDIT_EXISTANCE_STATUS + " TEXT,"
                + CONT_AUDIT_INTERNAL_MASTER_AUDIT_STATUS + " TEXT," + CONT_AUDIT_INTERNAL_MASTER_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_AUDIT_INTERNAL_DETAIL + " (" + CONT_AUDIT_INTERNAL_DETAIL_P_IA_D + " INTEGER PRIMARY KEY," + CONT_AUDIT_INTERNAL_DETAIL_P_IA_M + " INTEGER," + CONT_AUDIT_INTERNAL_DETAIL_P_ID + " INTEGER,"
                + CONT_AUDIT_INTERNAL_DETAIL_A_ID + " INTEGER," + CONT_AUDIT_INTERNAL_DETAIL_ASSET_SAP_ID + CONT_AUDIT_INTERNAL_DETAIL_AUDITOR_NAME + " TEXT," +
                " TEXT," + CONT_AUDIT_INTERNAL_DETAIL_RFID + " TEXT," + CONT_AUDIT_INTERNAL_DETAIL_LOCATION + " TEXT," + CONT_AUDIT_INTERNAL_DETAIL_ASSET_LOCATION + " TEXT,"
                + CONT_AUDIT_INTERNAL_DETAIL_AUDIT_START_DATE + " DATETIME," + CONT_AUDIT_INTERNAL_DETAIL_AUDIT_END_DATE + " DATETIME," + CONT_AUDIT_INTERNAL_DETAIL_AUDIT_EXISTANCE_STATUS + " TEXT,"
                + CONT_AUDIT_INTERNAL_DETAIL_AUDIT_STATUS + " TEXT," + CONT_AUDIT_INTERNAL_DETAIL_COMMENT + " TEXT)");

        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_ASSET_MASTER + " (" + CONT_ASSET_MASTER_A_ID + " INTEGER," + CONT_ASSET_MASTER_CLASS + " INTEGER," + CONT_ASSET_MASTER_ASSET_CLASS + " TEXT," + CONT_ASSET_MASTER_ASSET_SAP_ID + " INTEGER,"
                + CONT_ASSET_MASTER_SERIAL_NO + " INTEGER PRIMARY KEY," + CONT_ASSET_MASTER_QUANTITY + " INTERGER," + CONT_ASSET_MASTER_PLNT + " TEXT," + CONT_ASSET_MASTER_LOCATION + " TEXT," + CONT_ASSET_MASTER_ASSET_LOCATION + " TEXT," + CONT_ASSET_MASTER_ROOM +
                " TEXT," + CONT_ASSET_MASTER_COMPANY + " TEXT," + CONT_ASSET_MASTER_ASSET_STATUS + " TEXT," + CONT_ASSET_MASTER_ASSET_EXISTING_STATUS + " TEXT," + CONT_ASSET_MASTER_RFID + " TEXT)");


        sqLiteDatabase.execSQL("CREATE TABLE " + TAB_PLANT + " (" + CONT_PLANT_P_ID + " INTEGER," + CONT_PLANT_PLNT + " TEXT PRIMARY KEY," + CONT_PLANT_PLANT + " TEXT," + CONT_PLANT_LOCATION
                + " TEXT," + CONT_PLANT_ASSET_LOCATION + " TEXT," + CONT_DETAILS_AUDITOR_NAME + " TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
}
