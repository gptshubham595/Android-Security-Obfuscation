package v2;

import android.os.Bundle;
import b1.d1;
import d3.h;
import e3.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3558a = new LinkedHashSet();

    public a(d1 d1Var) {
        d1Var.l("androidx.savedstate.Restarter", this);
    }

    @Override // v2.d
    public final Bundle a() {
        Bundle bundleJ = r3.a.j((h[]) Arrays.copyOf(new h[0], 0));
        List listH0 = m.h0(this.f3558a);
        bundleJ.putStringArrayList("classes_to_restore", listH0 instanceof ArrayList ? (ArrayList) listH0 : new ArrayList<>(listH0));
        return bundleJ;
    }
}
