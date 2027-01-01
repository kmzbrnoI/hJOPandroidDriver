package cz.mendelu.xmarik.train_manager.helpers;

import android.content.Context;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;

public class WifiHelper {
    public static boolean isWifiOnAndConnected(Context context) {
        WifiManager wifiMgr = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);

        if (wifiMgr.isWifiEnabled()) { // Wi-Fi adapter is ON
            WifiInfo wifiInfo = wifiMgr.getConnectionInfo();
            return (wifiInfo.getSupplicantState() == SupplicantState.COMPLETED);
        }
        else {
            return false; // Wi-Fi adapter is OFF
        }
    }
}
