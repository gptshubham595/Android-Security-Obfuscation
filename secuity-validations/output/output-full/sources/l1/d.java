package l1;

import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1949a;

    public /* synthetic */ d(int i4) {
        this.f1949a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1949a) {
        }
        return r3.a.l(Integer.valueOf(((c) obj).f1936b), Integer.valueOf(((c) obj2).f1936b));
    }
}
