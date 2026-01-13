package h2;

import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.example.sample.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1406a = 0;

    static {
        new WeakHashMap();
    }

    public static void a(View view, p pVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(pVar != null ? new v(pVar) : null);
            return;
        }
        PathInterpolator pathInterpolator = u.f1429e;
        View.OnApplyWindowInsetsListener tVar = pVar != null ? new t(view, pVar) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, tVar);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(tVar);
        }
    }
}
