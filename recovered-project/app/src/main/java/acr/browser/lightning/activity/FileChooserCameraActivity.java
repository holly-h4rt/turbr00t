package acr.browser.lightning.activity;

import acr.browser.lightning.app.IDMContextWrapper;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.turbr00t.idm.R;
import i.d43;
import i.q2;
import i.rz0;
import i.v7;
import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FileChooserCameraActivity extends v7 {
    private static final String CAPTURE_PREFIX = "IMG_";
    private static final String EXTRA_CAPTURE_NAME = "captureName";
    private static final int REQUEST_CAMERA_PERMISSION = 1;

    public static Intent createIntent(Context context, File file) {
        return new Intent(context, (Class<?>) FileChooserCameraActivity.class).putExtra(EXTRA_CAPTURE_NAME, file.getName());
    }

    public static Uri getCaptureUri(Context context, File file) {
        return FileProvider.m2239(context, context.getPackageName() + ".provider", file);
    }

    public static File newCaptureFile(Context context) {
        LinkedHashMap linkedHashMap = rz0.O;
        return new File(new File(context.getCacheDir(), "file_chooser_camera"), CAPTURE_PREFIX + System.currentTimeMillis() + ".jpg");
    }

    private void startCamera() {
        String stringExtra = getIntent().getStringExtra(EXTRA_CAPTURE_NAME);
        LinkedHashMap linkedHashMap = rz0.O;
        File file = new File(getCacheDir(), "file_chooser_camera");
        if (stringExtra != null && stringExtra.startsWith(CAPTURE_PREFIX) && stringExtra.indexOf(File.separatorChar) < 0 && (file.isDirectory() || file.mkdirs())) {
            try {
                Uri captureUri = getCaptureUri(this, new File(file, stringExtra));
                Intent addFlags = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", captureUri).addFlags(33554435);
                addFlags.setClipData(ClipData.newRawUri("", captureUri));
                startActivity(addFlags);
            } catch (ActivityNotFoundException | IllegalArgumentException | SecurityException e) {
                e.printStackTrace();
            }
            finish();
        }
        d43.m4315(getApplicationContext(), getString(R.string.some_error_occurred_try_again), 1);
        finish();
    }

    @Override // i.v7, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(IDMContextWrapper.wrap(context, d43.m4567(context).f11010));
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
                startCamera();
            } else {
                q2.m8304(this, new String[]{"android.permission.CAMERA"}, 1);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == 1) {
            if (iArr.length > 0) {
                if (iArr[0] == 0) {
                    startCamera();
                    return;
                }
                d43.m4315(getApplicationContext(), getString(R.string.x_permission_denied, getString(R.string.permission_camera)), 1);
            }
            finish();
        }
    }
}
