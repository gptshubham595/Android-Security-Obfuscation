package h2;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import e2.j;
import h2.f;
import i.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final x f2418a = new x(2);

    /* renamed from: b, reason: collision with root package name */
    private static final Comparator f2419b = new Comparator() { // from class: h2.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b.a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private interface a {
        static a a(Context context, Uri uri) {
            return new C0046b(context, uri);
        }

        Cursor b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: h2.b$b, reason: collision with other inner class name */
    private static class C0046b implements a {

        /* renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f2420a;

        C0046b(Context context, Uri uri) {
            this.f2420a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // h2.b.a
        public Cursor b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f2420a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e5) {
                Log.w("FontsProvider", "Unable to query the content provider", e5);
                return null;
            }
        }

        @Override // h2.b.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f2420a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c {

        /* renamed from: a, reason: collision with root package name */
        String f2421a;

        /* renamed from: b, reason: collision with root package name */
        String f2422b;

        /* renamed from: c, reason: collision with root package name */
        List f2423c;

        c(String str, String str2, List list) {
            this.f2421a = str;
            this.f2422b = str2;
            this.f2423c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Objects.equals(this.f2421a, cVar.f2421a) && Objects.equals(this.f2422b, cVar.f2422b) && Objects.equals(this.f2423c, cVar.f2423c);
        }

        public int hashCode() {
            return Objects.hash(this.f2421a, this.f2422b, this.f2423c);
        }
    }

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i5 = 0; i5 < bArr.length; i5++) {
            byte b5 = bArr[i5];
            byte b6 = bArr2[i5];
            if (b5 != b6) {
                return b5 - b6;
            }
        }
        return 0;
    }

    private static List b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!Arrays.equals((byte[]) list.get(i5), (byte[]) list2.get(i5))) {
                return false;
            }
        }
        return true;
    }

    private static List d(h2.c cVar, Resources resources) {
        return cVar.b() != null ? cVar.b() : d2.a.b(resources, cVar.c());
    }

    static f.a e(Context context, List list, CancellationSignal cancellationSignal) {
        String strG;
        Typeface typefaceB;
        e3.a.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < list.size(); i5++) {
                h2.c cVar = (h2.c) list.get(i5);
                if (Build.VERSION.SDK_INT < 31 || (typefaceB = j.b((strG = cVar.g()))) == null || j.c(typefaceB) == null) {
                    ProviderInfo providerInfoF = f(context.getPackageManager(), cVar, context.getResources());
                    if (providerInfoF == null) {
                        return f.a.b(1, null);
                    }
                    arrayList.add(g(context, cVar, providerInfoF.authority, cancellationSignal));
                } else {
                    arrayList.add(new f.b[]{new f.b(strG, cVar.h())});
                }
            }
            return f.a.a(0, arrayList);
        } finally {
            e3.a.b();
        }
    }

    static ProviderInfo f(PackageManager packageManager, h2.c cVar, Resources resources) {
        e3.a.a("FontProvider.getProvider");
        try {
            List listD = d(cVar, resources);
            c cVar2 = new c(cVar.d(), cVar.e(), listD);
            ProviderInfo providerInfo = (ProviderInfo) f2418a.c(cVar2);
            if (providerInfo != null) {
                return providerInfo;
            }
            String strD = cVar.d();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strD, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strD);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(cVar.e())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strD + ", but package was not " + cVar.e());
            }
            List listB = b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listB, f2419b);
            for (int i5 = 0; i5 < listD.size(); i5++) {
                ArrayList arrayList = new ArrayList((Collection) listD.get(i5));
                Collections.sort(arrayList, f2419b);
                if (c(listB, arrayList)) {
                    f2418a.d(cVar2, providerInfoResolveContentProvider);
                    return providerInfoResolveContentProvider;
                }
            }
            e3.a.b();
            return null;
        } finally {
            e3.a.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2, types: [h2.b$a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static h2.f.b[] g(android.content.Context r16, h2.c r17, java.lang.String r18, android.os.CancellationSignal r19) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.b.g(android.content.Context, h2.c, java.lang.String, android.os.CancellationSignal):h2.f$b[]");
    }
}
