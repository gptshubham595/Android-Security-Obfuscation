package androidx.lifecycle;

import android.os.Bundle;
import b1.d1;
import com.example.sample.MainActivity;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m0 implements v2.d {

    /* renamed from: a, reason: collision with root package name */
    public final d1 f205a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f206b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f207c;

    /* renamed from: d, reason: collision with root package name */
    public final d3.l f208d;

    public m0(d1 d1Var, MainActivity mainActivity) {
        p3.g.e(d1Var, "savedStateRegistry");
        this.f205a = d1Var;
        this.f208d = a.a.x(new l0(mainActivity, 0));
    }

    @Override // v2.d
    public final Bundle a() {
        Bundle bundleJ = r3.a.j((d3.h[]) Arrays.copyOf(new d3.h[0], 0));
        Bundle bundle = this.f207c;
        if (bundle != null) {
            bundleJ.putAll(bundle);
        }
        for (Map.Entry entry : ((n0) this.f208d.getValue()).f210b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((b.e) ((h0) entry.getValue()).f195a.f1988a).a();
            if (!bundleA.isEmpty()) {
                p3.g.e(str, "key");
                bundleJ.putBundle(str, bundleA);
            }
        }
        this.f206b = false;
        return bundleJ;
    }
}
