package c1;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b2 implements b1.s1 {

    /* renamed from: d, reason: collision with root package name */
    public final int f669d;

    /* renamed from: e, reason: collision with root package name */
    public final List f670e;

    public b2(int i4, ArrayList arrayList) {
        this.f669d = i4;
        this.f670e = arrayList;
    }

    @Override // b1.s1
    public final boolean w() {
        return this.f670e.contains(this);
    }
}
