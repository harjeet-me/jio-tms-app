import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IConsignee } from '../consignee.model';

@Component({
  selector: 'jhi-consignee-detail',
  templateUrl: './consignee-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ConsigneeDetailComponent {
  consignee = input<IConsignee | null>(null);

  previousState(): void {
    window.history.back();
  }
}
