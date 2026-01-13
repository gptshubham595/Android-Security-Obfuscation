package androidx.lifecycle;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f188e;

    public /* synthetic */ e(int i4, Object obj) {
        this.f187d = i4;
        this.f188e = obj;
    }

    @Override // androidx.lifecycle.s
    public final void b(u uVar, o oVar) {
        switch (this.f187d) {
            case 0:
                new HashMap();
                j[] jVarArr = (j[]) this.f188e;
                if (jVarArr.length > 0) {
                    j jVar = jVarArr[0];
                    throw null;
                }
                if (jVarArr.length <= 0) {
                    return;
                }
                j jVar2 = jVarArr[0];
                throw null;
            default:
                if (oVar != o.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + oVar).toString());
                }
                uVar.a().f(this);
                m0 m0Var = (m0) this.f188e;
                if (m0Var.f206b) {
                    return;
                }
                Bundle bundleH = m0Var.f205a.h("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundleJ = r3.a.j((d3.h[]) Arrays.copyOf(new d3.h[0], 0));
                Bundle bundle = m0Var.f207c;
                if (bundle != null) {
                    bundleJ.putAll(bundle);
                }
                if (bundleH != null) {
                    bundleJ.putAll(bundleH);
                }
                m0Var.f207c = bundleJ;
                m0Var.f206b = true;
                return;
        }
    }
}
