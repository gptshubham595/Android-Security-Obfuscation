package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class f {

    /* renamed from: o, reason: collision with root package name */
    private static final Object f992o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static final Object f993p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private static volatile f f994q;

    /* renamed from: b, reason: collision with root package name */
    private final Set f996b;

    /* renamed from: e, reason: collision with root package name */
    private final b f999e;

    /* renamed from: f, reason: collision with root package name */
    final h f1000f;

    /* renamed from: g, reason: collision with root package name */
    private final j f1001g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f1002h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f1003i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f1004j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f1005k;

    /* renamed from: l, reason: collision with root package name */
    private final int f1006l;

    /* renamed from: m, reason: collision with root package name */
    private final int f1007m;

    /* renamed from: n, reason: collision with root package name */
    private final e f1008n;

    /* renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f995a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f997c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f998d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f1009b;

        /* renamed from: c, reason: collision with root package name */
        private volatile n f1010c;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0017a extends i {
            C0017a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f1012a.l(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f1012a.f1000f.a(new C0017a());
            } catch (Throwable th) {
                this.f1012a.l(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i5, int i6, int i7, boolean z4) {
            return this.f1009b.c(charSequence, i5, i6, i7, z4);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f1010c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f1012a.f1002h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f1012a.l(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f1010c = nVar;
            n nVar2 = this.f1010c;
            j jVar = this.f1012a.f1001g;
            e eVar = this.f1012a.f1008n;
            f fVar = this.f1012a;
            this.f1009b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f1003i, fVar.f1004j, androidx.emoji2.text.h.a());
            this.f1012a.m();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final f f1012a;

        b(f fVar) {
            this.f1012a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i5, int i6, int i7, boolean z4);

        abstract void c(EditorInfo editorInfo);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final h f1013a;

        /* renamed from: b, reason: collision with root package name */
        j f1014b;

        /* renamed from: c, reason: collision with root package name */
        boolean f1015c;

        /* renamed from: d, reason: collision with root package name */
        boolean f1016d;

        /* renamed from: e, reason: collision with root package name */
        int[] f1017e;

        /* renamed from: f, reason: collision with root package name */
        Set f1018f;

        /* renamed from: g, reason: collision with root package name */
        boolean f1019g;

        /* renamed from: h, reason: collision with root package name */
        int f1020h = -16711936;

        /* renamed from: i, reason: collision with root package name */
        int f1021i = 0;

        /* renamed from: j, reason: collision with root package name */
        e f1022j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            j2.c.d(hVar, "metadataLoader cannot be null.");
            this.f1013a = hVar;
        }

        protected final h a() {
            return this.f1013a;
        }

        public c b(int i5) {
            this.f1021i = i5;
            return this;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(o oVar) {
            return new p(oVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface e {
        boolean a(CharSequence charSequence, int i5, int i6, int i7);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0018f {
        public abstract void a(Throwable th);

        public abstract void b();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class g implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final List f1023m;

        /* renamed from: n, reason: collision with root package name */
        private final Throwable f1024n;

        /* renamed from: o, reason: collision with root package name */
        private final int f1025o;

        g(AbstractC0018f abstractC0018f, int i5) {
            this(Arrays.asList((AbstractC0018f) j2.c.d(abstractC0018f, "initCallback cannot be null")), i5, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f1023m.size();
            int i5 = 0;
            if (this.f1025o != 1) {
                while (i5 < size) {
                    ((AbstractC0018f) this.f1023m.get(i5)).a(this.f1024n);
                    i5++;
                }
            } else {
                while (i5 < size) {
                    ((AbstractC0018f) this.f1023m.get(i5)).b();
                    i5++;
                }
            }
        }

        g(Collection collection, int i5) {
            this(collection, i5, null);
        }

        g(Collection collection, int i5, Throwable th) {
            j2.c.d(collection, "initCallbacks cannot be null");
            this.f1023m = new ArrayList(collection);
            this.f1025o = i5;
            this.f1024n = th;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface h {
        void a(i iVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface j {
        androidx.emoji2.text.j a(o oVar);
    }

    private f(c cVar) {
        this.f1002h = cVar.f1015c;
        this.f1003i = cVar.f1016d;
        this.f1004j = cVar.f1017e;
        this.f1005k = cVar.f1019g;
        this.f1006l = cVar.f1020h;
        this.f1000f = cVar.f1013a;
        this.f1007m = cVar.f1021i;
        this.f1008n = cVar.f1022j;
        i.b bVar = new i.b();
        this.f996b = bVar;
        j jVar = cVar.f1014b;
        this.f1001g = jVar == null ? new d() : jVar;
        Set set = cVar.f1018f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f1018f);
        }
        this.f999e = new a(this);
        k();
    }

    public static f c() {
        f fVar;
        synchronized (f992o) {
            fVar = f994q;
            j2.c.e(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static f f(c cVar) {
        f fVar;
        f fVar2 = f994q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f992o) {
            try {
                fVar = f994q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f994q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean g() {
        return f994q != null;
    }

    private boolean i() {
        return e() == 1;
    }

    private void k() {
        this.f995a.writeLock().lock();
        try {
            if (this.f1007m == 0) {
                this.f997c = 0;
            }
            this.f995a.writeLock().unlock();
            if (e() == 0) {
                this.f999e.a();
            }
        } catch (Throwable th) {
            this.f995a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f1006l;
    }

    public int e() {
        this.f995a.readLock().lock();
        try {
            return this.f997c;
        } finally {
            this.f995a.readLock().unlock();
        }
    }

    public boolean h() {
        return this.f1005k;
    }

    public void j() {
        j2.c.e(this.f1007m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (i()) {
            return;
        }
        this.f995a.writeLock().lock();
        try {
            if (this.f997c == 0) {
                return;
            }
            this.f997c = 0;
            this.f995a.writeLock().unlock();
            this.f999e.a();
        } finally {
            this.f995a.writeLock().unlock();
        }
    }

    void l(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f995a.writeLock().lock();
        try {
            this.f997c = 2;
            arrayList.addAll(this.f996b);
            this.f996b.clear();
            this.f995a.writeLock().unlock();
            this.f998d.post(new g(arrayList, this.f997c, th));
        } catch (Throwable th2) {
            this.f995a.writeLock().unlock();
            throw th2;
        }
    }

    void m() {
        ArrayList arrayList = new ArrayList();
        this.f995a.writeLock().lock();
        try {
            this.f997c = 1;
            arrayList.addAll(this.f996b);
            this.f996b.clear();
            this.f995a.writeLock().unlock();
            this.f998d.post(new g(arrayList, this.f997c));
        } catch (Throwable th) {
            this.f995a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence n(CharSequence charSequence, int i5, int i6, int i7, int i8) {
        boolean z4;
        j2.c.e(i(), "Not initialized yet");
        j2.c.b(i5, "start cannot be negative");
        j2.c.b(i6, "end cannot be negative");
        j2.c.b(i7, "maxEmojiCount cannot be negative");
        j2.c.a(i5 <= i6, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        j2.c.a(i5 <= charSequence.length(), "start should be < than charSequence length");
        j2.c.a(i6 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i5 == i6) {
            return charSequence;
        }
        if (i8 != 1) {
            z4 = i8 != 2 ? this.f1002h : false;
        } else {
            z4 = true;
        }
        return this.f999e.b(charSequence, i5, i6, i7, z4);
    }

    public void o(AbstractC0018f abstractC0018f) {
        j2.c.d(abstractC0018f, "initCallback cannot be null");
        this.f995a.writeLock().lock();
        try {
            if (this.f997c == 1 || this.f997c == 2) {
                this.f998d.post(new g(abstractC0018f, this.f997c));
            } else {
                this.f996b.add(abstractC0018f);
            }
            this.f995a.writeLock().unlock();
        } catch (Throwable th) {
            this.f995a.writeLock().unlock();
            throw th;
        }
    }

    public void p(EditorInfo editorInfo) {
        if (!i() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f999e.c(editorInfo);
    }
}
