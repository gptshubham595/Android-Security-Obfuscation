package c1;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.example.sample.R;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class w2 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f949a = new LinkedHashMap();

    public static final z3.z a(Context context) {
        z3.z zVar;
        LinkedHashMap linkedHashMap = f949a;
        synchronized (linkedHashMap) {
            try {
                Object objF = linkedHashMap.get(context);
                if (objF == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    y3.c cVarA = y3.j.a(-1, null, 6);
                    a1.d dVar = new a1.d(new u2(contentResolver, uriFor, new v2(cVarA, a.a.o(Looper.getMainLooper())), cVarA, context, null));
                    w3.b1 b1Var = new w3.b1(null);
                    d4.e eVar = w3.a0.f3649a;
                    objF = z3.s.f(dVar, new b4.c(r3.a.G(b1Var, b4.o.f628a)), new z3.y(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objF);
                }
                zVar = (z3.z) objF;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    public static final v.u b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof v.u) {
            return (v.u) tag;
        }
        return null;
    }
}
