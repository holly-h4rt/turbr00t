package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.ui.PlayerView;
import com.turbr00t.idm.R;
import i.ab2;
import i.bw1;
import i.d1;
import i.dw1;
import i.ew1;
import i.fw1;
import i.j11;
import i.j83;
import i.jk;
import i.jw0;
import i.ka;
import i.ov1;
import i.p12;
import i.r02;
import i.r53;
import i.rv1;
import i.wg0;
import i.wv1;
import i.y21;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class PlayerView extends FrameLayout {

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f1351 = 0;
    public final Object O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ImageView f1352;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ImageView f1353;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final SubtitleView f1354;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final dw1 f1355;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AspectRatioFrameLayout f1356;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final View f1357;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f1358;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public boolean f1359;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public CharSequence f1360;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f1361;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f1362;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public Drawable f1363;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public wv1 f1364;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f1365;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f1366;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f1367;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final FrameLayout f1368;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final FrameLayout f1369;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final PlayerControlView f1370;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final Method f1371;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f1372;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final Handler f1373;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Class f1374;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final View f1375;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final TextView f1376;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f1377;

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [android.view.View, androidx.media3.ui.PlayerView, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v25, types: [android.view.SurfaceView] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public PlayerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Throwable th;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z4;
        boolean z5;
        int i11;
        Class<?> cls;
        Object obj;
        Method method;
        int i12;
        View view;
        TextureView textureView;
        dw1 dw1Var = new dw1(this);
        this.f1355 = dw1Var;
        this.f1373 = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f1356 = null;
            this.f1358 = null;
            this.f1357 = null;
            this.f1352 = null;
            this.f1353 = null;
            this.f1354 = null;
            this.f1375 = null;
            this.f1376 = null;
            this.f1370 = null;
            this.f1368 = null;
            this.f1369 = null;
            this.f1374 = null;
            this.f1371 = null;
            this.O = null;
            ImageView imageView = new ImageView(context);
            Resources resources = getResources();
            imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo, context.getTheme()));
            imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r02.f12641, i2, 0);
            try {
                boolean hasValue = obtainStyledAttributes.hasValue(42);
                int color = obtainStyledAttributes.getColor(42, 0);
                int resourceId = obtainStyledAttributes.getResourceId(22, R.layout.exo_player_view);
                boolean z6 = obtainStyledAttributes.getBoolean(50, true);
                int i13 = obtainStyledAttributes.getInt(3, 1);
                th = null;
                int resourceId2 = obtainStyledAttributes.getResourceId(9, 0);
                int i14 = obtainStyledAttributes.getInt(15, 0);
                boolean z7 = obtainStyledAttributes.getBoolean(51, true);
                int i15 = obtainStyledAttributes.getInt(45, 1);
                int i16 = obtainStyledAttributes.getInt(28, 0);
                z = z7;
                i3 = obtainStyledAttributes.getInt(38, 5000);
                boolean z8 = obtainStyledAttributes.getBoolean(14, true);
                boolean z9 = obtainStyledAttributes.getBoolean(4, true);
                int integer = obtainStyledAttributes.getInteger(35, 0);
                this.f1367 = obtainStyledAttributes.getBoolean(16, this.f1367);
                obtainStyledAttributes.getBoolean(13, true);
                obtainStyledAttributes.recycle();
                i9 = i16;
                z2 = z8;
                i6 = resourceId2;
                z3 = z9;
                i7 = i15;
                i11 = i13;
                z5 = z6;
                z4 = hasValue;
                i10 = color;
                i4 = resourceId;
                i8 = i14;
                i5 = integer;
            } catch (Throwable th2) {
                obtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            th = null;
            i3 = 5000;
            i4 = R.layout.exo_player_view;
            z = true;
            z2 = true;
            z3 = true;
            i5 = 0;
            i6 = 0;
            i7 = 1;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            z4 = false;
            z5 = true;
            i11 = 1;
        }
        LayoutInflater.from(context).inflate(i4, (ViewGroup) this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.f1356 = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i9);
        }
        View findViewById = findViewById(R.id.exo_shutter);
        this.f1358 = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i10);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            this.f1357 = th;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i7 != 2) {
                if (i7 == 3) {
                    try {
                        View view2 = (View) Class.forName("androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView").getConstructor(Context.class).newInstance(context);
                        this.f1357 = view2;
                        view = view2;
                    } catch (Exception e) {
                        ab2.m3400("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                        throw th;
                    }
                } else if (i7 != 4) {
                    ?? surfaceView = new SurfaceView(context);
                    textureView = surfaceView;
                    if (Build.VERSION.SDK_INT >= 34) {
                        d1.m4159(surfaceView);
                        textureView = surfaceView;
                    }
                } else {
                    try {
                        View view3 = (View) Class.forName("androidx.media3.exoplayer.video.VideoDecoderGLSurfaceView").getConstructor(Context.class).newInstance(context);
                        this.f1357 = view3;
                        view = view3;
                    } catch (Exception e2) {
                        ab2.m3400("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                        throw th;
                    }
                }
                view.setLayoutParams(layoutParams);
                view.setOnClickListener(dw1Var);
                view.setClickable(false);
                aspectRatioFrameLayout.addView(view, 0);
            } else {
                textureView = new TextureView(context);
            }
            this.f1357 = textureView;
            view = textureView;
            view.setLayoutParams(layoutParams);
            view.setOnClickListener(dw1Var);
            view.setClickable(false);
            aspectRatioFrameLayout.addView(view, 0);
        }
        this.f1368 = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.f1369 = (FrameLayout) findViewById(R.id.exo_overlay);
        this.f1352 = (ImageView) findViewById(R.id.exo_image);
        this.f1362 = i8;
        try {
            cls = Class.forName("androidx.media3.exoplayer.ExoPlayer");
            Class<?> cls2 = Class.forName("androidx.media3.exoplayer.image.ImageOutput");
            method = cls.getMethod("setImageOutput", cls2);
            obj = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: i.cw1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method2, Object[] objArr) {
                    int i17 = PlayerView.f1351;
                    if (!method2.getName().equals("onImageAvailable")) {
                        return null;
                    }
                    Bitmap bitmap = (Bitmap) objArr[1];
                    PlayerView playerView = PlayerView.this;
                    playerView.f1373.post(new bt1(3, playerView, bitmap));
                    return null;
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            obj = null;
            method = null;
        }
        this.f1374 = cls;
        this.f1371 = method;
        this.O = obj;
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f1353 = imageView2;
        this.f1365 = (!z5 || i11 == 0 || imageView2 == null) ? 0 : i11;
        if (i6 != 0) {
            this.f1363 = ContextCompat.getDrawable(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.f1354 = subtitleView;
        if (subtitleView != null) {
            subtitleView.m2385();
            subtitleView.m2384();
        }
        View findViewById2 = findViewById(R.id.exo_buffering);
        this.f1375 = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f1366 = i5;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.f1376 = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R.id.exo_controller);
        View findViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f1370 = playerControlView;
            i12 = 0;
        } else if (findViewById3 != null) {
            i12 = 0;
            playerControlView = new PlayerControlView(context, null, 0, attributeSet);
            this.f1370 = playerControlView;
            playerControlView.setId(R.id.exo_controller);
            playerControlView.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(playerControlView, indexOfChild);
        } else {
            i12 = 0;
            this.f1370 = null;
            playerControlView = null;
        }
        this.f1361 = playerControlView != null ? i3 : i12;
        this.f1377 = z2;
        this.f1359 = z3;
        this.f1372 = (!z || playerControlView == null) ? i12 : 1;
        if (playerControlView != null) {
            bw1 bw1Var = playerControlView.f1308;
            int i17 = bw1Var.f3467;
            if (i17 != 3 && i17 != 2) {
                bw1Var.m3861();
                bw1Var.m3862(2);
            }
            dw1 dw1Var2 = this.f1355;
            dw1Var2.getClass();
            playerControlView.f1305.add(dw1Var2);
        }
        if (z) {
            setClickable(true);
        }
        m2379();
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f1352;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            m2380();
        }
    }

    private void setImageOutput(ov1 ov1Var) {
        Class cls = this.f1374;
        if (cls == null || !cls.isAssignableFrom(ov1Var.getClass())) {
            return;
        }
        try {
            Method method = this.f1371;
            method.getClass();
            Object obj = this.O;
            obj.getClass();
            method.invoke(ov1Var, obj);
        } catch (IllegalAccessException | InvocationTargetException e) {
            jw0.m6359(e);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m2376(PlayerView playerView, Bitmap bitmap) {
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        ImageView imageView = playerView.f1352;
        if (imageView != null) {
            imageView.setVisibility(0);
            playerView.m2380();
        }
        View view = playerView.f1358;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        PlayerControlView playerControlView = this.f1370;
        if (!z || !m2381() || playerControlView.m2375()) {
            if (m2381()) {
                playerControlView.getClass();
                keyEvent.getKeyCode();
            }
            if (!super.dispatchKeyEvent(keyEvent)) {
                if (!z || !m2381()) {
                    return false;
                }
                m2382();
                return false;
            }
        }
        m2382();
        return true;
    }

    public List<p12> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        int i2 = 17;
        if (this.f1369 != null) {
            arrayList.add(new p12(i2));
        }
        if (this.f1370 != null) {
            arrayList.add(new p12(i2));
        }
        return j11.m6182(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f1368;
        if (frameLayout != null) {
            return frameLayout;
        }
        jk.m6313("exo_ad_overlay must be present for ad playback");
        return null;
    }

    public int getArtworkDisplayMode() {
        return this.f1365;
    }

    public boolean getControllerAutoShow() {
        return this.f1359;
    }

    public boolean getControllerHideOnTouch() {
        return this.f1377;
    }

    public int getControllerShowTimeoutMs() {
        return this.f1361;
    }

    public Drawable getDefaultArtwork() {
        return this.f1363;
    }

    public int getImageDisplayMode() {
        return this.f1362;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f1369;
    }

    public ov1 getPlayer() {
        return null;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f1356;
        aspectRatioFrameLayout.getClass();
        return aspectRatioFrameLayout.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f1354;
    }

    public boolean getUseArtwork() {
        return this.f1365 != 0;
    }

    public boolean getUseController() {
        return this.f1372;
    }

    public View getVideoSurfaceView() {
        return this.f1357;
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        m2381();
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        m2381();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i2) {
        y21.m9970(i2 == 0 || this.f1353 != null);
        if (this.f1365 != i2) {
            this.f1365 = i2;
            m2378();
        }
    }

    public void setAspectRatioListener(ka kaVar) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f1356;
        aspectRatioFrameLayout.getClass();
        aspectRatioFrameLayout.setAspectRatioListener(kaVar);
    }

    public void setControllerAnimationEnabled(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.f1359 = z;
    }

    public void setControllerHideDuringAds(boolean z) {
    }

    public void setControllerHideOnTouch(boolean z) {
        this.f1370.getClass();
        this.f1377 = z;
        m2379();
    }

    public void setControllerOnFullScreenModeChangedListener(rv1 rv1Var) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setOnFullScreenModeChangedListener(rv1Var);
    }

    public void setControllerShowTimeoutMs(int i2) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        this.f1361 = i2;
        if (playerControlView.m2375()) {
            m2383();
        }
    }

    public void setControllerVisibilityListener(ew1 ew1Var) {
        if (ew1Var != null) {
            setControllerVisibilityListener((wv1) null);
        }
    }

    public void setControllerVisibilityListener(wv1 wv1Var) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        wv1 wv1Var2 = this.f1364;
        if (wv1Var2 != wv1Var) {
            if (wv1Var2 != null) {
                playerControlView.f1305.remove(wv1Var2);
            }
            this.f1364 = wv1Var;
            if (wv1Var != null) {
                playerControlView.f1305.add(wv1Var);
                setControllerVisibilityListener((ew1) null);
            }
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        y21.m9970(this.f1376 != null);
        this.f1360 = charSequence;
        m2377();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f1363 != drawable) {
            this.f1363 = drawable;
            m2378();
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
    }

    public void setErrorMessageProvider(wg0 wg0Var) {
        if (wg0Var != null) {
            m2377();
        }
    }

    public void setFullscreenButtonClickListener(fw1 fw1Var) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setOnFullScreenModeChangedListener(this.f1355);
    }

    public void setFullscreenButtonState(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.m2372(z);
    }

    public void setImageDisplayMode(int i2) {
        y21.m9970(this.f1352 != null);
        if (this.f1362 != i2) {
            this.f1362 = i2;
            m2380();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f1367 != z) {
            this.f1367 = z;
            m2378();
        }
    }

    public void setMediaRouteButtonViewProvider(j83 j83Var) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setMediaRouteButtonViewProvider(j83Var);
    }

    public void setPlayer(ov1 ov1Var) {
        y21.m9970(Looper.myLooper() == Looper.getMainLooper());
        y21.m9975(ov1Var == null || ov1Var.m7767() == Looper.getMainLooper());
        if (ov1Var != null) {
            SubtitleView subtitleView = this.f1354;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            if (m2381()) {
                this.f1370.setPlayer(ov1Var);
            }
            View view = this.f1375;
            if (view != null) {
                view.setVisibility(8);
            }
            m2377();
            m2378();
            if (ov1Var.m7771()) {
                View view2 = this.f1357;
                if (view2 instanceof TextureView) {
                    ov1Var.m7766();
                } else if (view2 instanceof SurfaceView) {
                    ov1Var.m7769();
                }
                if (ov1Var.m7771()) {
                    ov1Var.m7772();
                    throw null;
                }
                int i2 = r53.f12757;
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f1356;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(0.0f);
                }
            }
            if (subtitleView != null && ov1Var.m7771()) {
                ov1Var.m7768();
                throw null;
            }
            ov1Var.m7770();
            setImageOutput(ov1Var);
            m2382();
        }
    }

    public void setRepeatToggleModes(int i2) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setRepeatToggleModes(i2);
    }

    public void setResizeMode(int i2) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f1356;
        aspectRatioFrameLayout.getClass();
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    public void setShowBuffering(int i2) {
        if (this.f1366 != i2) {
            this.f1366 = i2;
            View view = this.f1375;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public void setShowFastForwardButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.f1358;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        playerControlView.getClass();
        playerControlView.setTimeBarScrubbingEnabled(z);
    }

    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        PlayerControlView playerControlView = this.f1370;
        y21.m9970((z && playerControlView == null) ? false : true);
        setClickable(z || hasOnClickListeners());
        if (this.f1372 != z) {
            this.f1372 = z;
            if (!m2381()) {
                if (playerControlView != null) {
                    bw1 bw1Var = playerControlView.f1308;
                    int i2 = bw1Var.f3467;
                    if (i2 != 3 && i2 != 2) {
                        bw1Var.m3861();
                        if (bw1Var.f3463) {
                            (bw1Var.f3467 == 1 ? bw1Var.f3448 : bw1Var.f3452).start();
                        } else {
                            bw1Var.m3862(2);
                        }
                    }
                }
                m2379();
            }
            playerControlView.setPlayer(null);
            m2379();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f1357;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2377() {
        int i2;
        TextView textView = this.f1376;
        if (textView != null) {
            CharSequence charSequence = this.f1360;
            if (charSequence != null) {
                textView.setText(charSequence);
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2378() {
        if (this.f1367) {
            return;
        }
        ImageView imageView = this.f1353;
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
            imageView.setVisibility(4);
        }
        View view = this.f1358;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView2 = this.f1352;
        if (imageView2 != null) {
            imageView2.setVisibility(4);
            imageView2.setImageResource(android.R.color.transparent);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2379() {
        String str;
        Resources resources;
        int i2;
        PlayerControlView playerControlView = this.f1370;
        if (playerControlView != null && this.f1372) {
            if (!playerControlView.m2375()) {
                resources = getResources();
                i2 = R.string.exo_controls_show;
            } else if (this.f1377) {
                resources = getResources();
                i2 = R.string.exo_controls_hide;
            }
            str = resources.getString(i2);
            setContentDescription(str);
        }
        str = null;
        setContentDescription(str);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2380() {
        Drawable drawable;
        AspectRatioFrameLayout aspectRatioFrameLayout;
        ImageView imageView = this.f1352;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float f = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f1362 == 1) {
            f = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (imageView.getVisibility() == 0 && (aspectRatioFrameLayout = this.f1356) != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
        imageView.setScaleType(scaleType);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m2381() {
        if (!this.f1372) {
            return false;
        }
        this.f1370.getClass();
        return true;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2382() {
        if (m2381()) {
            PlayerControlView playerControlView = this.f1370;
            if (playerControlView.m2375()) {
                playerControlView.getShowTimeoutMs();
            }
            m2383();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2383() {
        if (m2381()) {
            PlayerControlView playerControlView = this.f1370;
            playerControlView.setShowTimeoutMs(0);
            bw1 bw1Var = playerControlView.f1308;
            PlayerControlView playerControlView2 = bw1Var.f3461;
            if (!playerControlView2.m2369()) {
                playerControlView2.setVisibility(0);
                playerControlView2.m2367();
                ImageView imageView = playerControlView2.f1324;
                if (imageView != null) {
                    imageView.requestFocus();
                }
            }
            bw1Var.m3859();
        }
    }
}
