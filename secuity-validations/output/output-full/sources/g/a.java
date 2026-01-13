package g;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends a.a {

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f1299b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f1300a;

    public a(int i4) {
        switch (i4) {
            case 1:
                this.f1300a = new Object();
                Executors.newFixedThreadPool(4, new b());
                break;
            default:
                this.f1300a = new a(1);
                break;
        }
    }
}
