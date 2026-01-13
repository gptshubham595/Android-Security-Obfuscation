package b;

import android.util.LongSparseArray;
import com.example.sample.MainActivity;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f248f;

    public /* synthetic */ b(int i4, Object obj, Object obj2) {
        this.f246d = i4;
        this.f247e = obj;
        this.f248f = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f246d) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.f247e;
                mainActivity.f38d.a(new c((v) this.f248f, mainActivity));
                break;
            default:
                a.a.p((j0.c) this.f247e, (LongSparseArray) this.f248f);
                break;
        }
    }
}
