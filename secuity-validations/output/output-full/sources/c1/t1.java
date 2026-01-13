package c1;

import android.view.View;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t1 extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f840e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(int i4) {
        super(1);
        this.f840e = i4;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        return Boolean.valueOf(((View) obj).getId() == this.f840e);
    }
}
