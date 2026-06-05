import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Asset } from '../models/asset.model';

@Injectable({ providedIn: 'root' })
export class AssetService {
  private baseUrl = 'http://localhost:8080/assets';

  constructor(private http: HttpClient) { }

  getAssets(): Observable<Asset[]> {
    return this.http.get<Asset[]>(this.baseUrl);
  }

  getAvailableAssets(category?: string): Observable<Asset[]> {
    const query = category ? '?category=' + encodeURIComponent(category) : '';
    return this.http.get<Asset[]>(this.baseUrl + '/available' + query);
  }

  addAsset(asset: Asset): Observable<Asset> {
    return this.http.post<Asset>(this.baseUrl, asset);
  }

  updateAsset(id: number, asset: Asset): Observable<Asset> {
    return this.http.put<Asset>(this.baseUrl + '/' + id, asset);
  }

  deleteAsset(id: number): Observable<string> {
    return this.http.delete(this.baseUrl + '/' + id, { responseType: 'text' });
  }
}
