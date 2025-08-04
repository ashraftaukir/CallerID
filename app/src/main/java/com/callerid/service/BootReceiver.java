import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.callerid.service.StarterService;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Restart service on boot/app update
        StarterService.onStartService(context);
    }
}